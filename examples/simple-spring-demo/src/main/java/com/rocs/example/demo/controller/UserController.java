package com.rocs.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName：UserController
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 示例用户接口 Controller，用于验证 java-repo-wiki 的接口扫描能力
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    /**
     * 查询用户列表
     * @return 示例用户列表文本
     */
    @GetMapping
    public String listUsers() {
        return "users";
    }

    /**
     * 创建用户
     * @return 创建结果文本
     */
    @PostMapping("/create")
    public String createUser() {
        return "created";
    }
}
