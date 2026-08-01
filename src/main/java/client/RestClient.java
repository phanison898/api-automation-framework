package client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class RestClient {

	public Response post(String endpoint, Object body) {

		return RestAssured.given().contentType(ContentType.JSON).body(body).post(endpoint);
	}

	public Response get(String endpoint) {

		return RestAssured.given().get(endpoint);
	}

}
