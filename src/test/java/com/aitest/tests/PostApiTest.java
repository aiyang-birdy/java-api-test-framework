package com.aitest.tests;

import com.aitest.base.BaseTest;
import com.aitest.client.PostClient;
import com.aitest.model.Post;
import com.aitest.dataprovider.TestDataProvider;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

/**
 * Post API 测试类
 */
public class PostApiTest extends BaseTest {

    private final PostClient postClient = new PostClient();

    @Test(description = "根据 userId 获取帖子列表")
    public void testGetPostsByUserId() {
        List<Post> posts = postClient.getPostsByUserId(1);
        Assert.assertFalse(posts.isEmpty(), "帖子列表不能为空");
        for (Post post : posts) {
            Assert.assertEquals(post.getUserId(), 1, "每篇帖子的 userId 应为1");
            Assert.assertNotNull(post.getTitle(), "帖子标题不能为空");
        }
    }

    @Test(description = "创建帖子 - 断言 201 和字段回显")
    public void testCreatePost() {
        Post newPost = Post.builder()
                .userId(1)
                .title("Test Post Title")
                .body("Test Post Body Content")
                .build();

        Post created = postClient.createPost(newPost);
        Assert.assertNotNull(created.getId(), "返回的 id 不能为空");
        Assert.assertEquals(created.getTitle(), newPost.getTitle(), "标题不匹配");
        Assert.assertEquals(created.getBody(), newPost.getBody(), "正文不匹配");
        Assert.assertEquals(created.getUserId(), newPost.getUserId(), "userId 不匹配");
    }

    @Test(description = "删除帖子 - 断言 200")
    public void testDeletePost() {
        Response response = postClient.deletePost(1);
        Assert.assertEquals(response.statusCode(), 200, "删除应返回 200");
    }

    @Test(description = "数据驱动创建帖子",
            dataProvider = "postDataProvider",
            dataProviderClass = TestDataProvider.class)
    public void testCreatePostWithDataProvider(int userId, String title, String body) {
        Post newPost = Post.builder()
                .userId(userId)
                .title(title)
                .body(body)
                .build();

        given()
                .spec(postClient.requestSpec)
                .body(newPost)
                .when()
                .post("/posts")
                .then()
                .statusCode(201);
    }

    @Test(description = "断言响应体包含必要字段")
    public void testGetPostResponseSchema() {
        given()
                .spec(postClient.requestSpec)
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body("id", org.hamcrest.Matchers.notNullValue())
                .body("userId", org.hamcrest.Matchers.notNullValue())
                .body("title", org.hamcrest.Matchers.notNullValue())
                .body("body", org.hamcrest.Matchers.notNullValue());
    }
}
