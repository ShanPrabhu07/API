package com.test;
import static io.restassured.RestAssured.given;

import com.pojo.GetCourse;

import io.restassured.path.json.JsonPath;

public class oAuthTest {

	public static void main(String[] args) {
		
		
	String response=	given()
		.formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParams("client_secret","erZOWM9g3UtwNRj340YYaK_W")
		.formParams("grant_type","client_credentials")
		.formParams("scope", "trust")
		.when().log().all()
		.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
		.asString();
	
	
	
	JsonPath js = new JsonPath(response);
	String at = js.getString("access_token");
	
	GetCourse gc = given()
	.queryParam("access_token", at)
	.when().log().all()
	.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);
	
	System.out.println(gc.getLinkedIn()); 
	
	System.out.println(gc.getCourses().getApi().get(1).getCourseTitle());
	
	int size = gc.getCourses().getApi().size();
	
	System.out.println(size);
	
	for(int i=0;i<size;i++) {
		
		if(gc.getCourses().getApi().get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing")) {
			
			System.out.println((gc.getCourses().getApi().get(i).getPrice()));
		}
	}
	}
	
	
	
}
