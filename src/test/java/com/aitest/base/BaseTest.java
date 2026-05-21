package com.aitest.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * 测试基类
 */
public class BaseTest {

    @BeforeMethod
    public void setUp() {
        // 测试前初始化（如有需要）
    }

    @AfterMethod
    public void tearDown() {
        // 测试后清理（如有需要）
    }
}
