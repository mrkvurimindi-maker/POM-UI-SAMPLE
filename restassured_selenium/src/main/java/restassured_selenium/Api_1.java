package restassured_selenium;

import static io.restassured.RestAssured.given;

import files.Api_1_payload;
import io.restassured.RestAssured;
import static org.hamcrest.Matchers.notNullValue;

public class Api_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//validate if Add place API is working as expected
		//given- all input details required to submit the request,
		//when-submit the api (Get,Post,Delete,Put, Resource details)
		//then- validate the response
		
		RestAssured.baseURI="https://reqres.in/";
		given().log().all().header("Postman-Token", "<calculated when request is sent>").header("Content-Type","application/json")
		.header("Accept", "*/*").header("Accept-Encoding", "gzip,defalte,br")
		.header("Connection", "keep-alive").header("x-api-key", "reqres-free-v1")
		.body(Api_1_payload.AddUser()).when()
				.post("api/register/klyn90")
				.then().log().all().assertThat().statusCode(201).header("server", "cloudflare")
				.body("id",notNullValue() );
		
		//.extract().response().asString();
		
		//System.out.println("the response is "+s);
		//System.out.flush();
	}

}