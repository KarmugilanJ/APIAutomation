package com.apiautomation;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import com.ReusableMethod;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public final class ApiAutomationApplication {
    private ApiAutomationApplication() {
    }

    public static void main(String[] args) {
        System.out.println("API Automation project is ready.");
        RestAssured.baseURI= "https://rahulshettyacademy.com/";
        String placeid= given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json").body(payload.Addplace()).when().post("/maps/api/place/add/json").
        then().log().all().assertThat().statusCode(200).body("scope",equalTo("APP")).header("server","Apache/2.4.52 (Ubuntu)").extract().response().asString();

        JsonPath km= ReusableMethod.rawToJson(placeid);
        String idValue=km.getString("place_id");
        System.out.println(idValue);

    given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json").body("{\r\n" + //
                        "\"place_id\":\""+idValue+"\",\r\n" + //
                        "\"address\":\""+payload.Updateplace()+"\",\r\n" + //
                        "\"key\":\"qaclick123\"\r\n" + //
                        "}\r\n" + //
                        "").when().put("/maps/api/place/update/json").
                        then().assertThat().log().all().statusCode(200).body("msg",equalTo("Address successfully updated"));

     String validateLocation=given().log().all().queryParam("key","qaclick123").
                            queryParam("place_id",idValue).
                            when().get("/maps/api/place/get/json").then().assertThat().log().all().statusCode(200).extract().response().asString();

       JsonPath yk= ReusableMethod.rawToJson(validateLocation);
       String validationFinal=yk.getString("address");
     if(validationFinal.equalsIgnoreCase(payload.Updateplace())){
        System.out.println("PASSED");
     }
        Assert.assertEquals(validationFinal, payload.Updateplace(), "Updated address does not match.");
    }
}
