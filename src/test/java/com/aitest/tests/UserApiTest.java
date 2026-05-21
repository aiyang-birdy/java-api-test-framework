package com.aitest.tests;

import com.aitest.base.BaseTest;
import com.aitest.client.UserClient;
import com.aitest.model.User;
import com.aitest.dataprovider.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

/**
 * User API 测试类
 */
public class UserApiTest extends BaseTest {

    private final UserClient userClient = new UserClient();

    @Test(description = "获取所有用户 - 断言状态码、非空、首条数据")
    public void testGetAllUsers() {
        List<User> users = userClient.getUsers();
        Assert.assertEquals(users.size(), 10, "用户数量应为10");
        Assert.assertEquals(users.get(0).getId(), 1, "第一个用户ID应为1");
        Assert.assertNotNull(users.get(0).getName(), "用户名不能为空");
    }

    @Test(description = "根据ID获取用户 - 断言字段值")
    public void testGetUserById() {
        User user = userClient.getUserById(1);
        Assert.assertEquals(user.getId(), 1, "用户ID不匹配");
        Assert.assertEquals(user.getName(), "Leanne Graham", "用户名不匹配");
        Assert.assertNotNull(user.getEmail(), "邮箱不能为空");
        Assert.assertNotNull(user.getAddress(), "地址不能为空");
        Assert.assertEquals(user.getAddress().getCity(), "Gwenborough", "城市不匹配");
    }

    @Test(description = "获取不存在的用户 - 断言404")
    public void testGetUserByIdNotFound() {
        given()
                .spec(userClient.requestSpec)
                .when()
                .get("/users/{id}", 999)
                .then()
                .statusCode(404);
    }

    @Test(description = "获取所有用户 - 响应时间断言")
    public void testGetAllUsersResponseTime() {
        given()
                .spec(userClient.requestSpec)
                .when()
                .get("/users")
                .then()
                .time(org.hamcrest.Matchers.lessThan(3000L));
    }

    @Test(description = "多用户ID数据驱动测试",
            dataProvider = "userIdProvider",
            dataProviderClass = TestDataProvider.class)
    public void testGetUsersByDataProvider(int id) {
        User user = userClient.getUserById(id);
        Assert.assertEquals(user.getId(), id, "用户ID不匹配: expected=" + id + ", actual=" + user.getId());
        Assert.assertNotNull(user.getName(), "用户名不能为空");
    }
}
