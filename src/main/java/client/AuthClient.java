package client;

import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import managers.TokenManager;
import models.request.LoginRequest;
import models.response.LoginResponse;
import models.response.MeResponse;

import static io.restassured.RestAssured.given;

public class AuthClient extends BaseTest {

    public LoginResponse login(LoginRequest request) {
        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .body(request)
                .when()
                        .post("/auth/login")
                .then()
                        .extract()
                        .response();
        return response.as(
                LoginResponse.class
        );
    }

    public MeResponse me() {
        Response response =
                given()
                        .contentType(ContentType.JSON)
                        .header("Authorization", "Bearer " + TokenManager.getToken())
                .when()
                        .get("/auth/me")
                .then()
                        .extract()
                        .response();
        return response.as(
                MeResponse.class
        );
    }

}