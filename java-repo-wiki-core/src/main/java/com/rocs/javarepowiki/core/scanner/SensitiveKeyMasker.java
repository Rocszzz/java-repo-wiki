package com.rocs.javarepowiki.core.scanner;

import java.util.Locale;
import java.util.Set;

/**
 * @ClassName：SensitiveKeyMasker
 * @Author: Rocs
 * @Date: 2026/05/27
 * @Description: 根据配置键名识别敏感配置并输出统一脱敏值
 */
public class SensitiveKeyMasker {

    private static final String MASKED_VALUE = "******";
    private static final Set<String> SENSITIVE_KEYWORDS = Set.of(
            "password",
            "secret",
            "token",
            "accesskey",
            "access-key",
            "access_key"
    );

    /**
     * 判断配置键是否包含敏感关键词
     * @param key 配置键
     * @return 包含敏感关键词返回 true
     */
    public boolean isSensitiveKey(String key) {
        if (key == null || key.isBlank()) {
            return false;
        }
        String normalizedKey = key.toLowerCase(Locale.ROOT);
        for (String keyword : SENSITIVE_KEYWORDS) {
            if (normalizedKey.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 对敏感值进行脱敏
     * @param value 原始值
     * @return 脱敏后的值
     */
    public String mask(String value) {
        if (value == null || value.isBlank()) {
            return "";
        }
        return MASKED_VALUE;
    }
}
