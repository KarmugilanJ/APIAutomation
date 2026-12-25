package com.apiautomation;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.junit.jupiter.api.Test;

import com.ReusableMethod;
import com.apiautomation.pojo_serializtion.Location;
import com.apiautomation.pojo_serializtion.Maps;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class addPlaceSpec {
   public static void main(String[] args) {
    
   
    Maps m= new Maps();
    m.setAccuracy(50);
    m.setAddress("29, side layout, dubail 09");
    m.setName("Frontlinae house");
    m.setWebsite("http://google.com");
    m.setLanguage("tamil");
    m.setPhone_number("phone_number");  
    List<String> TypesAdd=new ArrayList<>();
    TypesAdd.add("shoe paark11");
     TypesAdd.add("shop1aa");
    m.setTypes(TypesAdd);
    Location l= new Location();
    l.setLat(-38.383494);
    l.setLng(33.427362);

    m.setLocation(l);

 RequestSpecification req=(RequestSpecification) new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key","qaclick123").setContentType(ContentType.JSON);

        RestAssured.baseURI="https://rahulshettyacademy.com";
        Response response=given().log().all().contentType(ContentType.JSON).queryParams("key","qaclick123")
                        .body(m)
                        .when().post("/maps/api/place/add/json")
                .then().log().all().assertThat().statusCode(200).extract().response();
     
                     System.out.println(response.asString());
             
                    }
    
}
