package com.rocs.javarepowiki.core.model;

/**
 * @ClassName：ConfigurationEntryInfo
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 保存从配置文件中抽取的键值信息，敏感值会在扫描阶段完成脱敏
 */
public class ConfigurationEntryInfo {

    private final String sourceFile;
    private final String key;
    private final String value;
    private final boolean masked;

    /**
     * 创建配置项信息
     * @param sourceFile 配置来源文件
     * @param key 配置键
     * @param value 配置值
     * @param masked 是否已脱敏
     */
    public ConfigurationEntryInfo(String sourceFile, String key, String value, boolean masked) {
        this.sourceFile = sourceFile;
        this.key = key;
        this.value = value;
        this.masked = masked;
    }

    /**
     * 获取来源文件
     * @return 配置来源文件
     */
    public String getSourceFile() {
        return sourceFile;
    }

    /**
     * 获取配置键
     * @return 配置键
     */
    public String getKey() {
        return key;
    }

    /**
     * 获取配置值
     * @return 配置值
     */
    public String getValue() {
        return value;
    }

    /**
     * 判断是否已脱敏
     * @return 已脱敏返回 true
     */
    public boolean isMasked() {
        return masked;
    }
}
