package tests;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static  io.restassured.matcher.RestAssuredMatchers.*;
import io.restassured.response.Response;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class AllRequest {
	
	private int userid;


	@Test(priority = 1)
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
	
	
	@Test(priority = 2)
	public void postreq() {
		
		HashMap data=new HashMap();
		  data.put("name", "pooja");
	      data.put("emial", "pooja@gmial.com");
		
		userid = given()
		.contentType("application/json")
		.body(data)    //transfer paylaod 
		
		.when()
		   .post("http://localhost:3000/users").jsonPath().getInt("id");
		   
//		.then()
//		  .statusCode(201)
//		  .log().all();
	}

	
	@Test(dependsOnMethods = {"postreq"})
	public void puttreq() {
		
		HashMap data=new HashMap();
		  data.put("name", "abc");
	      data.put("emial", "abc@gmial.com");
		
		given()
		.contentType("application/json")
		.body(data)    //transfer paylaod 
		
		.when()
		   .put("http://localhost:3000/users/"+userid)
		   
		.then()
		  .statusCode(200)
		  .body("name", equalTo("abc"))
		  
		  .log().all();
	}
	
	
	
	@Test(priority = 3,dependsOnMethods = {"postreq"})
	public void delete() 
	
	{
		given()
		.contentType("application/json")
		
		.when()
		   .delete("http://localhost:3000/users/"+userid)
		   
		.then()
		  .statusCode(200)
		  .log().all();
		
		
	}
}
