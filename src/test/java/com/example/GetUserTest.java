package com.example;

import org.testng.annotations.Test;

import com.example.model.CreateUserRequest;
import com.example.model.CreateUserResponse;
import com.example.userapi.UserApi;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;
import static org.testng.Assert.*;

public class GetUserTest extends BaseTest{

    @Test
    public void getPublicUserDetails() {

        int userId = 1;

       UserApi userApi = new UserApi(
        requestSpec,
        dummyJsonSpec,
        responseSpec
);

        Response response = userApi.getUser(userId);

        assertEquals(response.statusCode(), 200);

        assertEquals(
                response.jsonPath().getInt("id"),
                userId
        );

        assertEquals(
                response.jsonPath().getString("username"),
                "Bret"
        );

    }

    @Test
    public void getAuthenticatedUserDetails() {

        UserApi userApi = new UserApi(
        requestSpec,
        dummyJsonSpec,
        responseSpec
);

        Response response = userApi.getAuthenticatedUser();

        assertEquals(response.statusCode(), 200);

        assertEquals(
        response.jsonPath().getString("username"),
        "emilys"
);



    }

}