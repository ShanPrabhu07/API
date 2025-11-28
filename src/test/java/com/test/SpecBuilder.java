package com.test;


import io.restassured.builder.RequestSpecBuilder;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import com.pojo.AddPlace;
import com.pojo.Location;

public class SpecBuilder {
	

	public static void main(String[] args) {
		
	AddPlace p = new AddPlace();
	p.setAccuracy(50);
	p.setAddress("chennai");
	p.setLanguage("Tamil");
	p.setPhone_number("987456321");
	p.setWebsite("https://qa.com");
	p.setName("Shan");
	
	List<String> a = new ArrayList<String>();
	a.add("123");
	a.add("456");
	
	p.setTypes(a);
	
	Location l = new Location();
	
	l.setLat(12.46);
	l.setLng(32.52);
	
	p.setLocation(l);
	
	//RestAssured.baseURI ="https://rahulshettyacademy.com";
	
	
	
	RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").
	addQueryParam("key","qaclick123").setContentType(ContentType.JSON).build();
	
	ResponseSpecification respo = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
	
//	String response=given().spec(req).body(p)
//			.when().post("/maps/api/place/add/json")
//	.then().spec(respo)
//	.extract().response().asString();
		
	RequestSpecification res=given().spec(req).body(p);
	
		Response response = res.when().post("/maps/api/place/add/json")
		.then().spec(respo)
		.extract().response();
		
		System.out.println(response);
		
	}
}
