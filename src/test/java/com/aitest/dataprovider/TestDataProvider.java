package com.aitest.dataprovider;

import org.testng.annotations.DataProvider;

/**
 * TestNG DataProvider，提供数据驱动测试的数据
 */
public class TestDataProvider {

    @DataProvider(name = "userIdProvider")
    public Object[][] userIdProvider() {
        return new Object[][]{
                {1},
                {2},
                {3}
        };
    }

    @DataProvider(name = "postDataProvider")
    public Object[][] postDataProvider() {
        return new Object[][]{
                {1, "First Post Title", "This is the first post body content."},
                {2, "Second Post Title", "This is the second post body content."},
                {3, "Third Post Title", "This is the third post body content."}
        };
    }
}
