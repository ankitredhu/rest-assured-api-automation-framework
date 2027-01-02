package com.example.userapi;

import com.example.helper.ApiHelper;
import com.example.model.CreateUserRequest;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class UserApi {

    private static final String USERS_ENDPOINT = "/users";

    private final ApiHelper apiHelper;

    public UserApi(
            RequestSpecification requestSpec,
            RequestSpecification dummyJsonSpec,
            ResponseSpecification responseSpec) {

        this.apiHelper = new ApiHelper(
                requestSpec,
                dummyJsonSpec,
                responseSpec);
    }

    public Response getUser(int userId) {
        return apiHelper.get(USERS_ENDPOINT + "/" + userId, false);
    }

    public Response createUser(CreateUserRequest request) {
        return apiHelper.post(USERS_ENDPOINT, request, false);
    }

    public Response updateUser(int userId, CreateUserRequest request) {
        return apiHelper.put(USERS_ENDPOINT + "/" + userId, request, false);
    }

    public Response deleteUser(int userId) {
        return apiHelper.delete(USERS_ENDPOINT + "/" + userId, false);
    }

    public Response getAuthenticatedUser() {
        return apiHelper.get("/auth/me", true);
    }

}