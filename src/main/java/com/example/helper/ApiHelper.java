package com.example.helper;

import static io.restassured.RestAssured.given;

import com.example.auth.AuthManager;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class ApiHelper {

    private final RequestSpecification requestSpec;
    private final ResponseSpecification responseSpec;

    public ApiHelper(
            RequestSpecification requestSpec,
            ResponseSpecification responseSpec) {

        this.requestSpec = requestSpec;
        this.responseSpec = responseSpec;
    }

    public Response get(String endpoint) {

        return given()
                .spec(requestSpec)
                .when()
                .get(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    public Response post(String endpoint, Object requestBody) {

        return given()
                .spec(requestSpec)
                .body(requestBody)
                .when()
                .post(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    public Response put(String endpoint, Object requestBody) {

        return given()
                .spec(requestSpec)
                .body(requestBody)
                .when()
                .put(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    public Response delete(String endpoint) {

        return given()
                .spec(requestSpec)
                .when()
                .delete(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    public Response getAuthenticated(String endpoint) {

    return given()
            .spec(requestSpec)
            .auth()
            .oauth2(AuthManager.getToken())
            .when()
            .get(endpoint)
            .then()
            .spec(responseSpec)
            .extract()
            .response();
    }

    public Response postAuthenticated(String endpoint, Object requestBody) {
        return given()
        .spec(requestSpec)
        .body(requestBody)
        .auth()
        .oauth2(AuthManager.getToken())
        .when()
        .post(endpoint)
        .then()
        .spec(responseSpec)
        .extract()
        .response();
    }

    public Response putAuthenticated(String endpoint, Object requestBody) {
        return given()
        .spec(requestSpec)
        .body(requestBody)
        .auth()
        .oauth2(AuthManager.getToken())
        .when()
        .put(endpoint)
        .then()
        .spec(responseSpec)
        .extract()
        .response();
    }

    public Response deleteAuthenticated(String endpoint) {
        return given()
        .spec(requestSpec)
        .auth()
        .oauth2(AuthManager.getToken())
        .when()
        .delete(endpoint)
        .then()
        .spec(responseSpec)
        .extract()
        .response();
    }

}