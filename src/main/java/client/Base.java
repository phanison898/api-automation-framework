package client;

import static io.restassured.RestAssured.given;

import com.google.gson.Gson;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import models.LoginRequest;

public class Base {

	public static void main(String[] args) {
		
		RestAssured.baseURI = "https://dummyjson.com";
		
		Gson gson = new Gson();
		
		LoginRequest login = new LoginRequest();
		login.setUsername("emilys");
		login.setPassword("emilyspass");
		login.setExpiresInMins(30);
		
		String body = gson.toJson(login);
		
		String accessToken = given()
			.contentType(ContentType.JSON)
			.body(body)
		.when()
			.post("/user/login")
		.then()
			.extract()
			.response()
			.jsonPath()
			.get("accessToken");
		
		
		given()
			.contentType(ContentType.JSON)
			.auth().oauth2(accessToken)
		.when()
			.get("/user/me")
		.then()
			.log().body();

	}

}
