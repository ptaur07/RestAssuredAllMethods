package tests;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static  io.restassured.matcher.RestAssuredMatchers.*;
import io.restassured.response.Response;

import static org.hamcrest.Matchers.*;


public class Payload_Pojo {

	@Test
	public void test() {
		
		POJO data=new POJO();
		data.setCity("New York");
		data.setZip(10001);
		
		CreateOuterdata data1= new CreateOuterdata();
		data1.setName("John Doe");
		data1.setAge(30);
		data1.setAddress(data);
		
		given()
		  .contentType("application/json")
		  .body(data1)  //to check data is correct or not.
		  .log().body()
		
		  .when()
		    .post("http://localhost:3000/person")
		
		  .then()
		  .statusCode(201)  //created successfully (post request.)
		  .log().all()
		  .body("name", equalTo("John Doe"))
		  .body("age", equalTo(30));
		 
		
	}
	
	
	
}
