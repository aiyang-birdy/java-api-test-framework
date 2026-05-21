package com.aitest.client;

import com.aitest.model.User;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;

import java.util.List;

/**
 * User API Client
 */
public class UserClient extends BaseClient {

    public List<User> getUsers() {
        return requestSpec.get("/users")
                .then()
                .extract()
                .body()
                .jsonPath()
                .getList(".", User.class);
    }

    public User getUserById(int id) {
        return requestSpec.get("/users/{id}", id)
                .then()
                .extract()
                .body()
                .jsonPath()
                .getObject(".", User.class);
    }
}
