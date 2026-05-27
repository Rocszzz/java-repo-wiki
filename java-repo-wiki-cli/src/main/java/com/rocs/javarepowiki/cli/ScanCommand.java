package com.rocs.javarepowiki.cli;

import com.rocs.javarepowiki.analyzer.spring.ControllerAnalyzer;
import com.rocs.javarepowiki.core.model.ProjectKnowledgeModel;
import com.rocs.javarepowiki.core.scanner.ProjectScanner;
import com.rocs.javarepowiki.renderer.AgentsMdRenderer;
import com.rocs.javarepowiki.renderer.MarkdownRenderer;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;
import picocli.CommandLine.Model.CommandSpec;
import picocli.CommandLine.Spec;

import java.nio.file.Path;
import java.util.concurrent.Callable;

/**
 * @ClassName：ScanCommand
 * @Author: Rocs
 * @Date: 2026/05/27 00:00
 * @Description: 执行项目扫描、基础分析和 Wiki 文档生成的 CLI 命令
 */
@Command(
        name = "java-repo-wiki",
        mixinStandardHelpOptions = true,
        version = "java-repo-wiki 0.1.0",
        description = "Scan a Java repository and generate Markdown wiki documents."
)
public class ScanCommand implements Callable<Integer> {

    @Spec
    private CommandSpec commandSpec;

    @Parameters(index = "0", arity = "0..1", description = "Project path to scan. Defaults to current directory.")
    private Path projectPath = Path.of(".");

    @Option(names = {"-o", "--output"}, description = "Output directory. Defaults to <project>/docs.")
    private Path outputDirectory;

    /**
     * 执行扫描命令
     * @return 退出码，0 表示成功
     * @throws Exception 扫描、分析或渲染失败时抛出
     */
    @Override
    public Integer call() throws Exception {
        Path normalizedProjectPath = projectPath.toAbsolutePath().normalize();
        Path normalizedOutputDirectory = resolveOutputDirectory(normalizedProjectPath);

        ProjectScanner projectScanner = new ProjectScanner();
        ProjectKnowledgeModel model = projectScanner.scan(normalizedProjectPath);
        new ControllerAnalyzer().analyze(model);
        new MarkdownRenderer().render(model, normalizedOutputDirectory);
        new AgentsMdRenderer().render(model, normalizedOutputDirectory);

        commandSpec.commandLine().getOut().println("Wiki documents generated at: " + normalizedOutputDirectory);
        return 0;
    }

    private Path resolveOutputDirectory(Path normalizedProjectPath) {
        if (outputDirectory == null) {
            return normalizedProjectPath.resolve("docs").toAbsolutePath().normalize();
        }
        return outputDirectory.toAbsolutePath().normalize();
    }
}
