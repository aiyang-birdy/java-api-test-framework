package com.aitest.client;

import com.aitest.model.Post;
import io.restassured.response.Response;

import java.util.List;

/**
 * Post API Client
 */
public class PostClient extends BaseClient {

    public List<Post> getPostsByUserId(int userId) {
        return requestSpec.queryParam("userId", userId)
                .get("/posts")
                .then()
                .extract()
                .body()
                .jsonPath()
                .getList(".", Post.class);
    }

    public Post createPost(Post post) {
        return requestSpec.body(post)
                .post("/posts")
                .then()
                .extract()
                .body()
                .jsonPath()
                .getObject(".", Post.class);
    }

    public Response deletePost(int id) {
        return requestSpec.delete("/posts/{id}", id);
    }
}
