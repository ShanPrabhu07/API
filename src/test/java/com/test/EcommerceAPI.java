package com.test;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;

import com.pojo.LoginReq;
import com.pojo.LoginResponse;
import com.pojo.OrderDetails;
import com.pojo.PlaceOrders;

public class EcommerceAPI {
	
	public static void main(String[] args) {
		
		
	RequestSpecification reqSpec = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
	.setContentType(ContentType.JSON).build();
	
	LoginReq lq = new LoginReq();
	
	lq.setUserEmail("test12@gmail.com");
	lq.setUserPassword("Api@123");
	
	RequestSpecification reqLogin = given().spec(reqSpec).body(lq);
		
	LoginResponse ls = reqLogin.when().post("/api/ecom/auth/login")
	.then().extract().response().as(LoginResponse.class);
	
	String userId = ls.getUserId();
	
	String AuthToken = ls.getToken();
	
	
	RequestSpecification addProducSpec = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
			.addHeader("authorization",AuthToken).build();
	
	RequestSpecification reqAddProdu=	given().log().all().spec(addProducSpec)
	.param("productName", "lap").param("productAddedBy",userId)
	.param("productCategory","fashion")
	.param("productSubCategory", "shirts").param("productPrice","1500")
	.param("productDescription", "Addias Originals").param("productFor","Men")
	.multiPart("productImage", new File("C:\\Users\\Prabhu\\Downloads\\RTL.png"));
	
	String addProduRes = reqAddProdu.when().post("/api/ecom/product/add-product").
	then().log().all().extract().response().asString();
	
	JsonPath js = new JsonPath(addProduRes);
	String productId = js.get("productId");
	
	RequestSpecification orderReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
	.addHeader("authorization",AuthToken).setContentType(ContentType.JSON).build();
	

	OrderDetails od = new OrderDetails();
	od.setCountry("India");
	od.setProductOrderedId(productId);
	
	List<OrderDetails> al = new ArrayList<OrderDetails>();
	al.add(od);
	
	
	PlaceOrders po = new PlaceOrders();
	po.setOrders(al);
	
	
	RequestSpecification createOrderReq = given().log().all().spec(orderReq).body(po);
	
	String responseOrder = createOrderReq.when().post("/api/ecom/order/create-order").
	then().log().all().extract().response().asString();
	
	System.out.println(responseOrder);
	
	JsonPath js12 = new JsonPath(responseOrder);
	List<Object> orderID = js12.getList("orders");
	String object = (String) orderID.get(0);
	System.out.println(object);
	
	RequestSpecification deleteSpec = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("Authorization", AuthToken)
			.setContentType(ContentType.JSON).build();
	
	
	RequestSpecification deletePath = given().log().all().spec(deleteSpec).pathParam("productId", productId);
	
	String deleteMsg = deletePath.when().delete("/api/ecom/product/delete-product/{productId}").then()
	.log().all().extract().asString();
	
	JsonPath js1 = new JsonPath(deleteMsg);
	
	String msg = js1.get("message");
	
	Assert.assertEquals("Product Deleted Successfully", msg);
	
	
	RequestSpecification deleteOrderSpec = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("authorization",AuthToken).setContentType(ContentType.JSON).build();
	
	RequestSpecification deleteOrderReq = given().log().all().spec(deleteOrderSpec).pathParam("order",object);
	
	String deleteOrder = deleteOrderReq.when().delete("/api/ecom/order/delete-order/{orderID}").then().log().all().extract().asString();
	
	JsonPath js13 = new JsonPath(deleteOrder);
	
	String deleteOrdermsg = js13.get("message");
	
	System.out.println(deleteOrdermsg);
	}

}
