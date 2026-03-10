package tests;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static  io.restassured.matcher.RestAssuredMatchers.*;
import io.restassured.response.Response;


public class deleteRequest {

	@Test
	public void delte() 
	
	{
		given()
		.contentType("application/json")
		
		.when()
		   .delete("http://localhost:3000/users/2")
		   
		.then()
		  .statusCode(200)
		  .log().all();
		
		
	}
}
