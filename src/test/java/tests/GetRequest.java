package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static  io.restassured.matcher.RestAssuredMatchers.*;
import io.restassured.response.Response;

import static org.hamcrest.Matchers.*;


public class GetRequest {
		
	@Test
	public void Get() {
	
	given()
	    .contentType("application/json")
	
	.when()
	     .get("http://localhost:3000/users/1")
	     
	.then()
	   .statusCode(200)
	   .body("id",equalTo(1))
	   .body("email",equalTo("rahul@example.com"))
	   .log().all();
	
	}
	

}
