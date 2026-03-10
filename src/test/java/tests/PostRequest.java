package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static  io.restassured.matcher.RestAssuredMatchers.*;
import io.restassured.response.Response;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;


public class PostRequest {
	
	@Test
	public void postreq() {
		
		HashMap data=new HashMap();
		  data.put("name", "smith");
	      data.put("emial", "smith@gmial.com");
		
		given()
		.contentType("application/json")
		.body(data)    //transfer paylaod 
		
		.when()
		   .post("http://localhost:3000/users")
		   
		.then()
		  .statusCode(201)
		 .body("name", equalTo("smith"))
		  .log().all();
	}

}
