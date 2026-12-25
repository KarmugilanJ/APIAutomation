package com.apiautomation;

import static io.restassured.RestAssured.given;

import io.restassured.path.json.JsonPath;

public class auth2O {
   
    public static void main(String[] args){
     String res=   given().queryParam("scope","https://www.googleapis.com/auth/userinfo.email").
                queryParam("auth_url","https://accounts.google.com/o/oauth2/v2/auth")
               .queryParam("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
               .queryParam("response_type", "code")
               .queryParam("redirect_uri", "https://rahulshettyacademy.com/getCourse.php")
               .when().post("https://www.googleapis.com/oauth2/v4/token")
               .then().extract().response().asString();

            JsonPath js =new JsonPath(res);
            String tokenID=js.getString("access_token");

            String loginId=given().queryParam("access_token",tokenID)
                          .when().post("https://rahulshettyacademy.com/getCourse.php").
                          then().extract().asString();
            } 
}
