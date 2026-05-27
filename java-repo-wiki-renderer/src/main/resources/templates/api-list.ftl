# ${model.projectName} 接口清单

> 本文档由 java-repo-wiki 自动生成。

<#if model.apiEndpoints?size == 0>
当前未识别到 `@RestController` 接口。
<#else>
| HTTP 方法 | 接口路径 | Controller | 方法 | 来源文件 |
| --- | --- | --- | --- | --- |
<#list model.apiEndpoints as endpoint>
| ${endpoint.httpMethod} | `${endpoint.path}` | `${endpoint.controllerClassName}` | `${endpoint.methodName}` | `${endpoint.sourceFile}` |
</#list>
</#if>
