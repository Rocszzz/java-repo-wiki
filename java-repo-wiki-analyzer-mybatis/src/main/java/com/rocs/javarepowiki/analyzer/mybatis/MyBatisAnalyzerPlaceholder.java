package com.rocs.javarepowiki.analyzer.mybatis;

/**
 * @ClassName：MyBatisAnalyzerPlaceholder
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 预留 MyBatis 分析模块入口，后续扩展 Mapper 接口和 Mapper XML 分析能力
 */
public class MyBatisAnalyzerPlaceholder {

    /**
     * 判断当前模块是否已提供完整分析能力
     * @return 第一阶段返回 false
     */
    public boolean isAvailable() {
        return false;
    }
}
