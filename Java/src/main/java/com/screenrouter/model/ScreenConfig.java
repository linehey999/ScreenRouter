package com.screenrouter.model;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScreenConfig {
    private String mode; // "auto" 或 "manual"
    private Integer interval; // 自动切换间隔时间（秒）
    private String currentPage; // 当前页面名称
    private String[] pages; // 所有页面名称数组
} 