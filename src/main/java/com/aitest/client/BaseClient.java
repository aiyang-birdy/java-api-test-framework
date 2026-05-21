package com.aitest.client;

import com.aitest.config.Config;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.log.LogDetail;
import io.restassured.specification.RequestSpecification;

/**
 * 基础 HTTP Client，封装 RestAssured 公共配置
 */
public class BaseClient {
    protected RequestSpecification requestSpec;

    public BaseClient() {
        this.requestSpec = new RequestSpecBuilder()
                .setBaseUri(Config.BASE_URL)
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .setConnectionTimeout(Config.TIMEOUT_MS)
                .setSocketTimeout(Config.TIMEOUT_MS)
                .build();
    }
}
