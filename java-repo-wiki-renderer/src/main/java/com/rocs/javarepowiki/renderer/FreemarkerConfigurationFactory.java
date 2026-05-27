package com.rocs.javarepowiki.renderer;

import freemarker.template.Configuration;
import freemarker.template.TemplateExceptionHandler;

import java.nio.charset.StandardCharsets;

/**
 * @ClassName：FreemarkerConfigurationFactory
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 创建统一的 Freemarker 配置，集中管理模板目录和编码
 */
public final class FreemarkerConfigurationFactory {

    private FreemarkerConfigurationFactory() {
    }

    /**
     * 创建 Freemarker 配置
     * @return Freemarker 配置对象
     */
    public static Configuration create() {
        Configuration configuration = new Configuration(Configuration.VERSION_2_3_33);
        configuration.setClassLoaderForTemplateLoading(
                FreemarkerConfigurationFactory.class.getClassLoader(),
                "templates"
        );
        configuration.setDefaultEncoding(StandardCharsets.UTF_8.name());
        configuration.setTemplateExceptionHandler(TemplateExceptionHandler.RETHROW_HANDLER);
        configuration.setLogTemplateExceptions(false);
        configuration.setWrapUncheckedExceptions(true);
        return configuration;
    }
}
