package com.rocs.javarepowiki.core.scanner;

import com.rocs.javarepowiki.core.model.ConfigurationEntryInfo;
import com.rocs.javarepowiki.core.model.FileType;
import com.rocs.javarepowiki.core.model.ProjectKnowledgeModel;
import com.rocs.javarepowiki.core.model.ScannedFileInfo;
import org.yaml.snakeyaml.Yaml;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;

/**
 * @ClassName：ProjectScanner
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 只读扫描 Java 项目中的 pom、Java、XML、YAML 文件并构建基础知识模型
 */
public class ProjectScanner {

    private final SensitiveKeyMasker sensitiveKeyMasker = new SensitiveKeyMasker();

    /**
     * 扫描指定项目路径
     * @param projectPath 待扫描项目根目录
     * @return 项目知识模型
     * @throws IOException 读取项目文件失败时抛出
     */
    public ProjectKnowledgeModel scan(Path projectPath) throws IOException {
        Path normalizedRoot = projectPath.toAbsolutePath().normalize();
        if (!Files.isDirectory(normalizedRoot)) {
            throw new IOException("项目路径不是有效目录: " + normalizedRoot);
        }
        ProjectKnowledgeModel model = new ProjectKnowledgeModel(normalizedRoot.getFileName().toString(), normalizedRoot);
        try (Stream<Path> paths = Files.walk(normalizedRoot)) {
            paths.filter(Files::isRegularFile)
                    .filter(this::isSupportedFile)
                    .sorted(Comparator.comparing(Path::toString))
                    .forEach(path -> collectFile(model, normalizedRoot, path));
        }
        return model;
    }

    private boolean isSupportedFile(Path path) {
        return resolveFileType(path) != null;
    }

    private void collectFile(ProjectKnowledgeModel model, Path projectRoot, Path path) {
        FileType fileType = resolveFileType(path);
        if (fileType == null) {
            return;
        }
        String relativePath = normalizePath(projectRoot.relativize(path));
        model.addScannedFile(new ScannedFileInfo(path, relativePath, fileType));
        if (FileType.YAML.equals(fileType)) {
            collectYamlEntries(model, path, relativePath);
        }
    }

    private FileType resolveFileType(Path path) {
        String fileName = path.getFileName().toString();
        String lowerFileName = fileName.toLowerCase();
        if ("pom.xml".equals(lowerFileName)) {
            return FileType.POM;
        }
        if (lowerFileName.endsWith(".java")) {
            return FileType.JAVA;
        }
        if (lowerFileName.endsWith(".xml")) {
            return FileType.XML;
        }
        if (lowerFileName.endsWith(".yml") || lowerFileName.endsWith(".yaml")) {
            return FileType.YAML;
        }
        return null;
    }

    private void collectYamlEntries(ProjectKnowledgeModel model, Path path, String relativePath) {
        Yaml yaml = new Yaml();
        try (InputStream inputStream = Files.newInputStream(path)) {
            Object loaded = yaml.load(inputStream);
            if (loaded instanceof Map<?, ?> map) {
                flattenYamlMap(model, relativePath, "", map);
            }
        } catch (IOException | RuntimeException exception) {
            // 配置解析失败不阻断项目扫描，后续可以在诊断模型中补充失败原因。
        }
    }

    private void flattenYamlMap(ProjectKnowledgeModel model, String sourceFile, String prefix, Map<?, ?> map) {
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (entry.getKey() == null) {
                continue;
            }
            String currentKey = prefix.isEmpty() ? entry.getKey().toString() : prefix + "." + entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map<?, ?> childMap) {
                flattenYamlMap(model, sourceFile, currentKey, childMap);
                continue;
            }
            boolean sensitive = sensitiveKeyMasker.isSensitiveKey(currentKey);
            String rawValue = Objects.toString(value, "");
            String displayValue = sensitive ? sensitiveKeyMasker.mask(rawValue) : rawValue;
            model.addConfigurationEntry(new ConfigurationEntryInfo(sourceFile, currentKey, displayValue, sensitive));
        }
    }

    private String normalizePath(Path path) {
        return path.toString().replace('\\', '/');
    }
}
