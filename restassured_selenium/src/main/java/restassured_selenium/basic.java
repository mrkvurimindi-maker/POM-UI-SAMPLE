package restassured_selenium;

import static io.restassured.RestAssured.given;

import files.payload;
import io.restassured.RestAssured;

public class basic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//validate if Add place API is working as expected
		//given- all input details required to submit the request,
		//when-submit the api (Get,Post,Delete,Put, Resource details)
		//then- validate the response
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body(payload.AddPlace()).when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(209).header("server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
		
		//System.out.println("the response is "+s);
		//System.out.flush();
	}

}
