package com.rocs.javarepowiki.core.model;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @ClassName：ProjectKnowledgeModel
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 汇总项目扫描和分析结果，为渲染器提供统一数据模型
 */
public class ProjectKnowledgeModel {

    private final String projectName;
    private final Path projectRoot;
    private final List<ScannedFileInfo> scannedFiles = new ArrayList<>();
    private final List<ApiEndpointInfo> apiEndpoints = new ArrayList<>();
    private final List<ConfigurationEntryInfo> configurationEntries = new ArrayList<>();

    /**
     * 创建项目知识模型
     * @param projectName 项目名称
     * @param projectRoot 项目根目录
     */
    public ProjectKnowledgeModel(String projectName, Path projectRoot) {
        this.projectName = projectName;
        this.projectRoot = projectRoot;
    }

    /**
     * 获取项目名称
     * @return 项目名称
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * 获取项目根目录
     * @return 项目根目录
     */
    public Path getProjectRoot() {
        return projectRoot;
    }

    /**
     * 添加扫描文件
     * @param scannedFile 扫描文件信息
     */
    public void addScannedFile(ScannedFileInfo scannedFile) {
        scannedFiles.add(scannedFile);
    }

    /**
     * 添加接口信息
     * @param apiEndpoint 接口信息
     */
    public void addApiEndpoint(ApiEndpointInfo apiEndpoint) {
        apiEndpoints.add(apiEndpoint);
    }

    /**
     * 添加配置项信息
     * @param configurationEntry 配置项信息
     */
    public void addConfigurationEntry(ConfigurationEntryInfo configurationEntry) {
        configurationEntries.add(configurationEntry);
    }

    /**
     * 获取全部扫描文件
     * @return 不可变扫描文件列表
     */
    public List<ScannedFileInfo> getScannedFiles() {
        return Collections.unmodifiableList(scannedFiles);
    }

    /**
     * 获取全部接口信息
     * @return 不可变接口列表
     */
    public List<ApiEndpointInfo> getApiEndpoints() {
        return Collections.unmodifiableList(apiEndpoints);
    }

    /**
     * 获取全部配置项信息
     * @return 不可变配置项列表
     */
    public List<ConfigurationEntryInfo> getConfigurationEntries() {
        return Collections.unmodifiableList(configurationEntries);
    }
}
