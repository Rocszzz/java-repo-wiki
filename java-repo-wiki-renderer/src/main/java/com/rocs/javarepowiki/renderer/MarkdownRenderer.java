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
 * @ClassName：MarkdownRenderer
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 使用 Freemarker 将项目知识模型渲染为 Markdown Wiki 文档
 */
public class MarkdownRenderer {

    private static final String API_DOC_FILE_NAME = "04-接口清单.md";
    private final Configuration configuration;

    /**
     * 创建 Markdown 渲染器
     */
    public MarkdownRenderer() {
        this.configuration = FreemarkerConfigurationFactory.create();
    }

    /**
     * 渲染接口清单文档
     * @param model 项目知识模型
     * @param outputDirectory 输出目录
     * @throws IOException 写入文件失败时抛出
     */
    public void render(ProjectKnowledgeModel model, Path outputDirectory) throws IOException {
        Files.createDirectories(outputDirectory);
        Path targetFile = outputDirectory.resolve(API_DOC_FILE_NAME);
        renderTemplate("api-list.ftl", model, targetFile);
    }

    private void renderTemplate(String templateName, ProjectKnowledgeModel model, Path targetFile) throws IOException {
        try (Writer writer = Files.newBufferedWriter(targetFile, StandardCharsets.UTF_8)) {
            Template template = configuration.getTemplate(templateName);
            template.process(Map.of("model", model), writer);
        } catch (TemplateException exception) {
            throw new IOException("渲染 Markdown 模板失败: " + templateName, exception);
        }
    }
}
