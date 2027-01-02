
package com.example.auth;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class AuthManager {

        private static final int EXPIRES_IN_MINS = 30;

        private static final String AUTH_BASE_URI = "https://dummyjson.com";

        private static String accessToken;
        private static long tokenExpiryTime;

        public static synchronized String getToken() {

                // Reuse token if it is still valid
                if (accessToken != null &&
                                System.currentTimeMillis() < tokenExpiryTime) {

                        return accessToken;
                }

                // Prepare authentication credentials
                Map<String, Object> credentials = new HashMap<>();
                credentials.put("username", "emilys");
                credentials.put("password", "emilyspass");
                credentials.put("expiresInMins", EXPIRES_IN_MINS);

                // Record request start time
                long requestStartTime = System.currentTimeMillis();

                // Execute authentication request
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

                // Extract token and expiry duration
                String newToken = response.jsonPath().getString("accessToken");

                if (newToken == null || newToken.isBlank()) {
                        throw new RuntimeException(
                                        "Authentication token was not generated. Response: "
                                                        + response.asPrettyString());
                }

                accessToken = newToken;

                long validityMillis = EXPIRES_IN_MINS * 60 * 1000L;

                long refreshBufferMillis = 2 * 60 * 1000L;

                long buffer = Math.min(
                                refreshBufferMillis,
                                validityMillis / 10);

                tokenExpiryTime = requestStartTime
                                + validityMillis
                                - buffer;

                return accessToken;
        }
}
