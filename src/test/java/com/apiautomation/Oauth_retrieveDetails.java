package com.apiautomation;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.ReusableMethod;
import com.apiautomation.pojo.GetCourseDetails;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class Oauth_retrieveDetails {
    @Test(dataProvider = "Yaazhvi")
    public void addBook(String clientId, String Secret, String grantType, String Scope) {
        
        String[] Coursenames={"Selenium Webdriver Java","Cypress","Protractor"};
        RestAssured.baseURI = "https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token";
        String response = given().formParams("client_id", clientId)
                .formParams("client_secret", Secret)
                .formParams("grant_type", grantType)
                .formParams("scope", Scope).log().all()
                .when().post()
                .then().assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath js = ReusableMethod.rawToJson(response);
        String accessToken = js.getString("access_token");

        System.out.println(accessToken);

        GetCourseDetails apiCourseTitle = given().queryParams("access_token", accessToken)
                .when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails")
                .as(GetCourseDetails.class);

        System.out.println(apiCourseTitle.getLinkedIn());
        for (int r = 0; r < ((apiCourseTitle.getCourses().getApi().size())); r++) {
            if ((apiCourseTitle.getCourses().getApi().get(r).getCourseTitle()).equals("SoapUI Webservices testing")) {
                System.out.println(apiCourseTitle.getCourses().getApi().get(r).getPrice());
            }
        }
      ArrayList<String> ExpectedValue = new ArrayList<String>();

        for (int s = 0; s < apiCourseTitle.getCourses().getWebAutomation().size(); s++) {
            ExpectedValue.add(apiCourseTitle.getCourses().getWebAutomation().get(s).getCourseTitle());
        }
        List<String> ActualValue=Arrays.asList(Coursenames);

        Assert.assertTrue(ExpectedValue.equals(ActualValue));
    }
    
    @DataProvider(name = "Yaazhvi")
    public Object[][] newFormDetails() {
        return new Object[][] { { "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com",
                "erZOWM9g3UtwNRj340YYaK_W", "client_credentials", "trust" } };
    }

}