package com.rocs.javarepowiki.core.model;

/**
 * @ClassName：FileType
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 定义项目扫描阶段识别到的文件类型，方便后续分析器按类型消费文件
 */
public enum FileType {
    /**
     * Maven pom.xml 文件。
     */
    POM,

    /**
     * Java 源码文件。
     */
    JAVA,

    /**
     * XML 配置或 Mapper 文件。
     */
    XML,

    /**
     * YAML 或 YML 配置文件。
     */
    YAML
}
