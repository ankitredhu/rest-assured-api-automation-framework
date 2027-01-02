package com.example.helper;

import static io.restassured.RestAssured.given;

import com.example.auth.AuthManager;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class ApiHelper {

    private final RequestSpecification requestSpec;
    private final RequestSpecification dummyJsonSpec;
    private final ResponseSpecification responseSpec;

    public ApiHelper(
            RequestSpecification requestSpec,
            RequestSpecification dummyJsonSpec,
            ResponseSpecification responseSpec) {

        this.requestSpec = requestSpec;
        this.dummyJsonSpec = dummyJsonSpec;
        this.responseSpec = responseSpec;
    }

    private RequestSpecification getRequest(boolean authenticated) {

        RequestSpecification request = given()
                .spec(authenticated ? dummyJsonSpec : requestSpec);

        if (authenticated) {
            request.auth().oauth2(AuthManager.getToken());
        }

        return request;
    }

    public Response get(String endpoint, boolean authenticated) {

        return getRequest(authenticated)
                .when()
                .get(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    public Response post(String endpoint, Object requestBody,
            boolean authenticated) {

        return getRequest(authenticated)
                .body(requestBody)
                .when()
                .post(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    public Response put(String endpoint, Object requestBody,
            boolean authenticated) {

        return getRequest(authenticated)
                .body(requestBody)
                .when()
                .put(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

    public Response delete(String endpoint, boolean authenticated) {

        return getRequest(authenticated)
                .when()
                .delete(endpoint)
                .then()
                .spec(responseSpec)
                .extract()
                .response();
    }

}