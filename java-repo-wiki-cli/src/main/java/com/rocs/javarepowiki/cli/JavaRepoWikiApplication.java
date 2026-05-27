package com.rocs.javarepowiki.cli;

import picocli.CommandLine;

/**
 * @ClassName：JavaRepoWikiApplication
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: java-repo-wiki 命令行程序入口
 */
public class JavaRepoWikiApplication {

    /**
     * 启动命令行程序
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        int exitCode = new CommandLine(new ScanCommand()).execute(args);
        System.exit(exitCode);
    }
}
