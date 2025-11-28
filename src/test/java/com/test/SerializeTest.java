package com.test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import com.pojo.AddPlace;
import com.pojo.Location;

public class SerializeTest {
	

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
	
	RestAssured.baseURI ="https://rahulshettyacademy.com";
		
		
	String res=given().log().all().queryParam("key","qaclick123").body(p)
		.when().post("/maps/api/place/add/json")
		.then().assertThat().statusCode(200)
		.extract().response().asString();
		
	}
}
