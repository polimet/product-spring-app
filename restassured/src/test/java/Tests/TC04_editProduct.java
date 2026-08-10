package Tests;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static org.testng.Assert.assertEquals;

public class TC04_editProduct {

	@Test
	public void editProduct(){

		RestAssured.baseURI= "http://localhost:8080/api/productlist/v1";

		// The backend has no dedicated update endpoint - /createproduct upserts
		// on productId (JPA merge on the String @Id), so editing reuses it.
		Map<String,Object> requestParams = new HashMap<String,Object>();
		requestParams.put("productId", "5");
		requestParams.put("productName", "Iphone");
		requestParams.put("productPrice", "85000");
		requestParams.put("productDesc", "Good storage");
		requestParams.put("productQuantity", "1");
		requestParams.put("productType", "Mobile");

		List<Map<String,Object>> jsonArrayPayload = new ArrayList<>();
		jsonArrayPayload.add(requestParams);

		RequestSpecification editRequest = RestAssured.given();
		editRequest.header("Content-Type","application/json");
		editRequest.body(jsonArrayPayload);

		Response editResponse = editRequest.request(Method.POST,"/createproduct");

		System.out.println("Response body : " + editResponse.getBody().asString());
		System.out.println("status code:" + editResponse.getStatusCode());

		assertEquals(editResponse.getStatusCode(), 200);
		assertEquals(editResponse.jsonPath().get("response"), "Successfully product created");

		// Verify the edit actually landed in the database
		Response getResponse = RestAssured.given().request(Method.GET, "/getlist");
		assertEquals(getResponse.getStatusCode(), 200);

		String updatedPrice = getResponse.jsonPath().getString("find { it.productId == '5' }.productPrice");
		String updatedDesc = getResponse.jsonPath().getString("find { it.productId == '5' }.productDesc");

		assertEquals(updatedPrice, "85000");
		assertEquals(updatedDesc, "Good storage");
	}

}
