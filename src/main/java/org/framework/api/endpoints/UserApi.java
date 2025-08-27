package org.framework.api.endpoints;

import org.framework.models.request.UserRequest;
import org.framework.models.response.UserResponse;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {

    public static Response createUser(UserRequest userRequest) {
        return given()
                .contentType(ContentType.JSON)
                .body(userRequest)
                .when()
                .post("/users");
    }

    public static Response getUser() {
        return given()
                .when()
                .get("/api/v1/Activities");
    }
}
