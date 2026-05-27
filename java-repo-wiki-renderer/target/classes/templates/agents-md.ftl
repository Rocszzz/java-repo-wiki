# AGENTS.md

> 本文件由 java-repo-wiki 自动生成，用于帮助编码代理理解当前项目。

## 项目概览

- 项目名称：`${model.projectName}`
- 项目根目录：`${model.projectRoot}`
- 已扫描文件数：${model.scannedFiles?size}
- 已识别接口数：${model.apiEndpoints?size}

## 扫描范围

本次扫描包含 `pom.xml`、`src/main/java` 下 Java 源码、XML 文件、YAML 配置文件等受支持文件。扫描过程仅读取文件，不修改被扫描项目源代码。

## 接口摘要

<#if model.apiEndpoints?size == 0>
当前未识别到接口。
<#else>
<#list model.apiEndpoints as endpoint>
- `${endpoint.httpMethod} ${endpoint.path}`：`${endpoint.controllerClassName}.${endpoint.methodName}`，来源 `${endpoint.sourceFile}`
</#list>
</#if>

## 配置脱敏说明

配置键包含 `password`、`secret`、`token`、`accessKey`、`access-key`、`access_key` 时，输出值会被替换为 `******`。
