package com.apiautomation;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.ReusableMethod;
import com.apiautomation.pojo_serializtion.LoginResponse;
import com.apiautomation.pojo_serializtion.ProductCreation;
import com.apiautomation.pojo_serializtion.orderItems;
import com.apiautomation.pojo_serializtion.orderList;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;

public class e2eCommerce {
    @Test(dataProvider = "Moni")
    public void endToendFlow(String email, String passkey, String productName) {
       //setting up
        RequestSpecification req = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON)
                .build();
        //input pojo
        ProductCreation loginData = new ProductCreation();
        loginData.setUserPassword(passkey);
        loginData.setUserEmail(email);

       //Login
        RequestSpecification loginReq = given().log().all().spec(req).body(loginData);
        LoginResponse response = loginReq.when()
                .post("/api/ecom/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .as(LoginResponse.class);
        System.out.println(response.getToken());

       //createProduct
       RequestSpecification productCreation= given().log().all().baseUri("https://rahulshettyacademy.com").header("Authorization",response.getToken())
                                             .param("productName",productName)
                                             .param("productAddedBy", response.getUserId())
                                             .param("productCategory", "Cakess")
                                             .param("productSubCategory", "Decors")
                                             .param("productPrice", "1880")
                                             .param("productDescription", "Eatables")
                                             .param("productFor", "Child")
                                             .multiPart("productImage", new File("C:\\Users\\HEMALATHA\\Desktop\\6th oct\\TRAD7893.jpg"));
       String productResponse=productCreation.when().post("/api/ecom/product/add-product").then().extract().response().asString();
       JsonPath js1=ReusableMethod.rawToJson(productResponse);
       System.out.println(js1.getString("productId"));
     

       //PlaceOrder
       orderItems ot=new orderItems();
       ot.setCountry("India");
       ot.setProductOrderedId(js1.getString("productId"));
      List<orderItems> orderList=new ArrayList<orderItems>();
      orderList.add(ot);
       orderList ol=new orderList();
       ol.setOrders(orderList);

       RequestSpecification reqPlaceorder=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                                          .setContentType(ContentType.JSON).addHeader("Authorization",response.getToken())
                                          .build();

      RequestSpecification placeOrder=given().log().all().spec(reqPlaceorder).body(ol);
      String orderIDs=placeOrder.when().post("/api/ecom/order/create-order").
                      then().extract().response().asString();

     System.out.println(orderIDs);

     String message= given().log().all().spec(reqPlaceorder).pathParam("productId",ot.getProductOrderedId()).when()
                     .delete("/api/ecom/product/delete-product/{productId}").then()
                     .extract().response().asString();
      System.out.println(message);                                
    }

    @DataProvider(name = "Moni")
    public Object[][] inputdata() {
        return new Object[][]{{"apikumar@gmail.com", "Karz@123", "BirthdayCake"}};
    }
}
