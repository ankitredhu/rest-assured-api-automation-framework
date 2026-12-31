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
    public void getUserDetails() {

        int userId = 1;

        UserApi userApi = new UserApi(requestSpec, responseSpec);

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
public void verifyAuthenticatedUser() {

    UserApi userApi = new UserApi(requestSpec, responseSpec);

    Response response = userApi.getAuthenticatedUser();

    assertEquals(response.statusCode(), 200);

    assertEquals(
        response.jsonPath().getString("username"),
        "emilys"
    );
}

    @Test
    public void createUser() {
        Map<String, Object> requestBody = new HashMap<>();

    requestBody.put("name", "Ankit Redhu");
    requestBody.put("username", "ankit");
    requestBody.put("email", "ankit@example.com");
       given()
    .spec(requestSpec)
    .body(requestBody)
.when()
    .post("/users")
.then()
    .spec(responseSpec)
    .statusCode(201)
    .body("name", equalTo("Ankit Redhu"))
    .body("username", equalTo("ankit"))
    .body("email", equalTo("ankit@example.com"))
    .body("id", instanceOf(Integer.class))
    .log().body();

    }

    @Test
    public void createUserUsingPojo() {
        CreateUserRequest request = new CreateUserRequest(
    "Ankit Redhu",
    "ankit",
    "ankit@example.com"
);
        CreateUserResponse response =
        given()
            .spec(requestSpec)
            .body(request)
        .when()
            .post("/users")
        .then()
            .spec(responseSpec)
            .extract()
            .as(CreateUserResponse.class);

            assertEquals(response.getName(), "Ankit Redhu");
            assertEquals(response.getEmail(), "ankit@example.com");
            assertEquals(response.getUsername(), "ankit");
            assertNotNull(response.getId());

    }

     @Test
    public void testBearerAuthentication() {

        Map<String, Object> loginBody = new HashMap<>();

        loginBody.put("username", "emilys");
        loginBody.put("password", "emilyspass");
        loginBody.put("expiresInMins", 30);

        String token = given()
        .baseUri("https://dummyjson.com")
        .contentType(ContentType.JSON)
        .body(loginBody)
        .when()
        .post("/auth/login")
        .then()
        .statusCode(200)
        .extract()
        .path("accessToken");

        assertNotNull(token);

        given()
    .baseUri("https://dummyjson.com")
    .header("Authorization", "Bearer " + token)
.when()
    .get("/auth/me")
.then()
    .statusCode(200)
    .body("username", equalTo("emilys"));


    }

    @Test
public void testInvalidCredentials() {

    Map<String, Object> loginBody = new HashMap<>();

    loginBody.put("username", "emilys");
    loginBody.put("password", "wrongpassword123");

    given()
        .baseUri("https://dummyjson.com")
        .contentType(ContentType.JSON)
        .body(loginBody)
    .when()
        .post("/auth/login")
    .then()
        .statusCode(400)
        .body("message", equalTo("Invalid credentials"));
}

@Test
public void testInvalidToken() {

    String invalidToken = "invalidToken123";

    given()
        .baseUri("https://dummyjson.com")
        .header("Authorization", "Bearer " + invalidToken)
    .when()
        .get("/auth/me")
    .then()
        .statusCode(401)
        .body("message", notNullValue());

}

@Test
    public void testApiChaining() {


        Map<String, Object> requestBody = new HashMap<>();

requestBody.put("name", "Ankit Redhu");
requestBody.put("username", "ankit");
requestBody.put("email", "ankit@example.com");


        Response response =
    given()
        .baseUri("https://jsonplaceholder.typicode.com")
        .contentType(ContentType.JSON)
        .body(requestBody)
    .when()
        .post("/users")
    .then()
        .statusCode(201)
        .extract()
        .response();

        int userId = response.jsonPath().getInt("id");


        Response getResponse = given()
    .baseUri("https://jsonplaceholder.typicode.com")
    .pathParam("id", userId)
.when()
    .get("/users/{id}")
    .then()
    .log().status()
    .extract().response();

    System.out.println(getResponse.statusCode());
System.out.println(getResponse.asString());

        Response deleteResponse = given()
    .baseUri("https://jsonplaceholder.typicode.com")
    .pathParam("id", userId)
.when()
    .delete("/users/{id}")
.then()
    .extract().response();

    System.out.println("delete response" + deleteResponse.asString());

    }
}