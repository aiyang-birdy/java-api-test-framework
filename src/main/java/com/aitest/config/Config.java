package com.aitest.config;

/**
 * 全局配置类
 */
public class Config {
    public static final String BASE_URL = System.getProperty("base.url", "https://jsonplaceholder.typicode.com");
    public static final int TIMEOUT_MS = 10000;
    public static final String ENV = System.getProperty("env", "prod");
}
