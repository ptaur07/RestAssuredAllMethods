package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static  io.restassured.matcher.RestAssuredMatchers.*;
import io.restassured.response.Response;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class PutRequest {

	private Object userid;

	@Test(dependsOnMethods = {"PostRequest"})
	public void putreq() {
		
		HashMap data=new HashMap();
		  data.put("name", "jemmy");
	      data.put("emial", "jemmy@gmial.com");
		
		userid=given()
		.contentType("application/json")
		.body(data)    //transfer paylaod 
		
		.when()
		   .put("http://localhost:3000/users/6"+userid)
		   
		.then()
		  .statusCode(201)
		  .body("name", equalTo("jemmy"))
		  
		  .log().all();
	}
}
