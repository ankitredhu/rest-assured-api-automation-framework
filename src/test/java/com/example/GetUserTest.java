package com.example;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.example.userapi.UserApi;
import io.restassured.response.Response;

import static org.testng.Assert.*;

public class GetUserTest extends BaseTest {

        private UserApi publicUserApi;
        private UserApi authenticatedUserApi;

        @BeforeClass
        public void initializeApis() {

                publicUserApi = new UserApi(requestSpec, responseSpec);

                authenticatedUserApi = new UserApi(dummyJsonSpec, responseSpec);
        }

        @Test
        public void getPublicUserDetails() {

                int userId = 1;

                Response response = publicUserApi.getUser(userId);

                assertEquals(response.statusCode(), 200);

                assertEquals(
                                response.jsonPath().getInt("id"),
                                userId);

                assertEquals(
                                response.jsonPath().getString("username"),
                                "Bret");

        }

        @Test
        public void getAuthenticatedUserDetails() {

                Response response = authenticatedUserApi.getAuthenticatedUser();

                assertEquals(response.statusCode(), 200);

                assertEquals(
                                response.jsonPath().getString("username"),
                                "emilys");

        }

}