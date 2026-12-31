package com.example.auth;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AuthManager {

    private static final String AUTH_BASE_URI =
            "https://dummyjson.com";

    private static String accessToken;

    public static synchronized String getToken() {

        if (accessToken != null) {
            return accessToken;
        }

        Map<String, Object> credentials = new HashMap<>();
        credentials.put("username", "emilys");
        credentials.put("password", "emilyspass");
        credentials.put("expiresInMins", 30);

        Response response = given()
                .baseUri(AUTH_BASE_URI)
                .contentType(ContentType.JSON)
                .body(credentials)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .response();

        accessToken = response.jsonPath().getString("accessToken");

        if (accessToken == null || accessToken.isBlank()) {
            throw new RuntimeException("Authentication token was not generated");
        }

        return accessToken;
    }
}