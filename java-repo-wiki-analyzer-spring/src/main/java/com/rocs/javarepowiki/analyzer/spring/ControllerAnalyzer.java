package com.rocs.javarepowiki.analyzer.spring;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.AnnotationExpr;
import com.github.javaparser.ast.expr.Expression;
import com.github.javaparser.ast.expr.MemberValuePair;
import com.github.javaparser.ast.expr.StringLiteralExpr;
import com.rocs.javarepowiki.core.model.ApiEndpointInfo;
import com.rocs.javarepowiki.core.model.FileType;
import com.rocs.javarepowiki.core.model.ProjectKnowledgeModel;
import com.rocs.javarepowiki.core.model.ScannedFileInfo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/**
 * @ClassName：ControllerAnalyzer
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 使用 JavaParser 识别 Spring MVC Controller 类和基础接口映射信息
 */
public class ControllerAnalyzer {

    /**
     * 分析项目中的 Controller 接口
     * @param model 项目知识模型
     */
    public void analyze(ProjectKnowledgeModel model) {
        for (ScannedFileInfo scannedFile : model.getScannedFiles()) {
            if (!FileType.JAVA.equals(scannedFile.getFileType())) {
                continue;
            }
            analyzeJavaFile(model, scannedFile);
        }
    }

    private void analyzeJavaFile(ProjectKnowledgeModel model, ScannedFileInfo scannedFile) {
        try {
            CompilationUnit compilationUnit = StaticJavaParser.parse(scannedFile.getAbsolutePath());
            for (ClassOrInterfaceDeclaration classDeclaration : compilationUnit.findAll(ClassOrInterfaceDeclaration.class)) {
                if (isRestController(classDeclaration)) {
                    collectControllerEndpoints(model, scannedFile, classDeclaration);
                }
            }
        } catch (IOException | RuntimeException exception) {
            // 单个源码解析失败不影响整体文档生成，后续可扩展诊断报告输出解析失败文件。
        }
    }

    private boolean isRestController(ClassOrInterfaceDeclaration classDeclaration) {
        return classDeclaration.getAnnotations().stream()
                .map(annotation -> annotation.getName().getIdentifier())
                .anyMatch("RestController"::equals);
    }

    private void collectControllerEndpoints(
            ProjectKnowledgeModel model,
            ScannedFileInfo scannedFile,
            ClassOrInterfaceDeclaration classDeclaration) {
        String classPath = extractFirstPath(classDeclaration.getAnnotationByName("RequestMapping")).orElse("");
        for (MethodDeclaration methodDeclaration : classDeclaration.getMethods()) {
            for (ApiMapping apiMapping : extractMethodMappings(methodDeclaration)) {
                String endpointPath = joinPath(classPath, apiMapping.path());
                model.addApiEndpoint(new ApiEndpointInfo(
                        apiMapping.httpMethod(),
                        endpointPath,
                        classDeclaration.getNameAsString(),
                        methodDeclaration.getNameAsString(),
                        scannedFile.getRelativePath()
                ));
            }
        }
    }

    private List<ApiMapping> extractMethodMappings(MethodDeclaration methodDeclaration) {
        List<ApiMapping> apiMappings = new ArrayList<>();
        for (AnnotationExpr annotation : methodDeclaration.getAnnotations()) {
            String annotationName = annotation.getName().getIdentifier();
            if ("GetMapping".equals(annotationName)) {
                apiMappings.add(new ApiMapping("GET", extractFirstPath(Optional.of(annotation)).orElse("")));
            } else if ("PostMapping".equals(annotationName)) {
                apiMappings.add(new ApiMapping("POST", extractFirstPath(Optional.of(annotation)).orElse("")));
            } else if ("RequestMapping".equals(annotationName)) {
                apiMappings.add(new ApiMapping(extractRequestMethod(annotation), extractFirstPath(Optional.of(annotation)).orElse("")));
            }
        }
        return apiMappings;
    }

    private String extractRequestMethod(AnnotationExpr annotation) {
        Optional<Expression> methodValue = findPairValue(annotation, "method");
        if (methodValue.isEmpty()) {
            return "ALL";
        }
        String text = methodValue.get().toString().toUpperCase(Locale.ROOT);
        if (text.contains("GET")) {
            return "GET";
        }
        if (text.contains("POST")) {
            return "POST";
        }
        return text.replace("REQUESTMETHOD.", "");
    }

    private Optional<String> extractFirstPath(Optional<AnnotationExpr> optionalAnnotation) {
        if (optionalAnnotation.isEmpty()) {
            return Optional.empty();
        }
        AnnotationExpr annotation = optionalAnnotation.get();
        Optional<Expression> value = findPairValue(annotation, "value").or(() -> findPairValue(annotation, "path"));
        if (value.isEmpty() && annotation.isSingleMemberAnnotationExpr()) {
            value = Optional.of(annotation.asSingleMemberAnnotationExpr().getMemberValue());
        }
        return value.flatMap(this::extractStringValue);
    }

    private Optional<Expression> findPairValue(AnnotationExpr annotation, String name) {
        if (!annotation.isNormalAnnotationExpr()) {
            return Optional.empty();
        }
        NodeList<MemberValuePair> pairs = annotation.asNormalAnnotationExpr().getPairs();
        for (MemberValuePair pair : pairs) {
            if (name.equals(pair.getNameAsString())) {
                return Optional.of(pair.getValue());
            }
        }
        return Optional.empty();
    }

    private Optional<String> extractStringValue(Expression expression) {
        if (expression instanceof StringLiteralExpr stringLiteralExpr) {
            return Optional.of(stringLiteralExpr.getValue());
        }
        if (expression.isArrayInitializerExpr()) {
            return expression.asArrayInitializerExpr().getValues().stream()
                    .filter(StringLiteralExpr.class::isInstance)
                    .map(StringLiteralExpr.class::cast)
                    .map(StringLiteralExpr::getValue)
                    .findFirst();
        }
        return Optional.empty();
    }

    private String joinPath(String classPath, String methodPath) {
        String left = normalizePath(classPath);
        String right = normalizePath(methodPath);
        if (left.isEmpty()) {
            return right.isEmpty() ? "/" : right;
        }
        if (right.isEmpty()) {
            return left;
        }
        return left + "/" + right.substring(1);
    }

    private String normalizePath(String path) {
        if (path == null || path.isBlank()) {
            return "";
        }
        String normalizedPath = path.trim();
        return normalizedPath.startsWith("/") ? normalizedPath : "/" + normalizedPath;
    }

    private record ApiMapping(String httpMethod, String path) {
    }
}
