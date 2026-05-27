package com.rocs.javarepowiki.core.model;

/**
 * @ClassName：ApiEndpointInfo
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 表示 Controller 中识别到的 HTTP 接口信息
 */
public class ApiEndpointInfo {

    private final String httpMethod;
    private final String path;
    private final String controllerClassName;
    private final String methodName;
    private final String sourceFile;

    /**
     * 创建接口信息
     * @param httpMethod HTTP 方法
     * @param path 接口路径
     * @param controllerClassName Controller 类名
     * @param methodName Java 方法名
     * @param sourceFile 来源文件
     */
    public ApiEndpointInfo(
            String httpMethod,
            String path,
            String controllerClassName,
            String methodName,
            String sourceFile) {
        this.httpMethod = httpMethod;
        this.path = path;
        this.controllerClassName = controllerClassName;
        this.methodName = methodName;
        this.sourceFile = sourceFile;
    }

    /**
     * 获取 HTTP 方法
     * @return HTTP 方法
     */
    public String getHttpMethod() {
        return httpMethod;
    }

    /**
     * 获取接口路径
     * @return 接口路径
     */
    public String getPath() {
        return path;
    }

    /**
     * 获取 Controller 类名
     * @return Controller 类名
     */
    public String getControllerClassName() {
        return controllerClassName;
    }

    /**
     * 获取 Java 方法名
     * @return Java 方法名
     */
    public String getMethodName() {
        return methodName;
    }

    /**
     * 获取来源文件
     * @return 来源文件
     */
    public String getSourceFile() {
        return sourceFile;
    }
}
