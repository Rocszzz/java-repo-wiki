package com.rocs.javarepowiki.core.model;

import java.nio.file.Path;

/**
 * @ClassName：ScannedFileInfo
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 保存扫描到的文件路径、相对路径和文件类型信息
 */
public class ScannedFileInfo {

    private final Path absolutePath;
    private final String relativePath;
    private final FileType fileType;

    /**
     * 创建扫描文件信息
     * @param absolutePath 文件绝对路径
     * @param relativePath 相对项目根目录的路径
     * @param fileType 文件类型
     */
    public ScannedFileInfo(Path absolutePath, String relativePath, FileType fileType) {
        this.absolutePath = absolutePath;
        this.relativePath = relativePath;
        this.fileType = fileType;
    }

    /**
     * 获取文件绝对路径
     * @return 文件绝对路径
     */
    public Path getAbsolutePath() {
        return absolutePath;
    }

    /**
     * 获取相对路径
     * @return 相对项目根目录的路径
     */
    public String getRelativePath() {
        return relativePath;
    }

    /**
     * 获取文件类型
     * @return 文件类型
     */
    public FileType getFileType() {
        return fileType;
    }
}
