package com.rocs.javarepowiki.renderer;

import com.rocs.javarepowiki.core.model.ProjectKnowledgeModel;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

/**
 * @ClassName：AgentsMdRenderer
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 根据扫描结果生成供编码代理阅读的 AGENTS.md 项目说明
 */
public class AgentsMdRenderer {

    private final Configuration configuration;

    /**
     * 创建 AGENTS.md 渲染器
     */
    public AgentsMdRenderer() {
        this.configuration = FreemarkerConfigurationFactory.create();
    }

    /**
     * 渲染 AGENTS.md 文件
     * @param model 项目知识模型
     * @param outputDirectory 输出目录
     * @throws IOException 写入文件失败时抛出
     */
    public void render(ProjectKnowledgeModel model, Path outputDirectory) throws IOException {
        Files.createDirectories(outputDirectory);
        Path targetFile = outputDirectory.resolve("AGENTS.md");
        try (Writer writer = Files.newBufferedWriter(targetFile, StandardCharsets.UTF_8)) {
            Template template = configuration.getTemplate("agents-md.ftl");
            template.process(Map.of("model", model), writer);
        } catch (TemplateException exception) {
            throw new IOException("渲染 AGENTS.md 模板失败", exception);
        }
    }
}
