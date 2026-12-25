package com.apiautomation;

import static io.restassured.RestAssured.*;

import java.io.File;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.ReusableMethod;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
public class jira_TicketCreation {
    @Test(dataProvider="Thala")
    public void createJiraTicket(String summary,String description,String Path){
      RestAssured.baseURI="https://vetri117vetri.atlassian.net" ;
      String jira_ResponeTic= given().header("Content-Type","application/json")
      .header("Authorization","Basic dmV0cmkxMTd2ZXRyaUBnbWFpbC5jb206QVRBVFQzeEZmR0YwS0ZJal9nZEFLRWt6SVBmNkVJbkFyTkt4NzRxemVKc3FWRzNFajR3d2JZV2ZfTVd1TkdwaEwtTTBYUEktQjE3LV9IOGEzaXRNd19YaWpCOEJ3SnVReWFSS2ZuUHhPNWRjcGdsX1RtbDdUWEp2UmRuSnBadk9iek5jcWRVX2psczBjeS1YOTVXenpkSE5uMGswNWxvZ0RLTEFVVEllRXZCbldzcWRKSDF1Wk44PUZDNzM1NzUz")
    .body(payload.createTicketJira(summary,description))
    .when().post("/rest/api/3/issue")
    .then().log().all().assertThat().statusCode(201).extract()
    .response().asString();

    JsonPath js=ReusableMethod.rawToJson(jira_ResponeTic);
    String id=js.getString("id");

    given().pathParam("key", id).
    headers("X-Atlassian-Token","no-check")
   .header("Authorization","Basic dmV0cmkxMTd2ZXRyaUBnbWFpbC5jb206QVRBVFQzeEZmR0YwS0ZJal9nZEFLRWt6SVBmNkVJbkFyTkt4NzRxemVKc3FWRzNFajR3d2JZV2ZfTVd1TkdwaEwtTTBYUEktQjE3LV9IOGEzaXRNd19YaWpCOEJ3SnVReWFSS2ZuUHhPNWRjcGdsX1RtbDdUWEp2UmRuSnBadk9iek5jcWRVX2psczBjeS1YOTVXenpkSE5uMGswNWxvZ0RLTEFVVEllRXZCbldzcWRKSDF1Wk44PUZDNzM1NzUz")
    .multiPart("file",new File(Path))
    .post("/rest/api/3/issue/{key}/attachments")
    .then().assertThat().statusCode(200);
    


    }
    @DataProvider(name="Thala")
    public Object[][] mulTickets(){
      return new Object[][] {{"Test","mass","C:\\Users\\HEMALATHA\\Pictures\\0012.png"},{"mvm","dubba","C:\\Users\\HEMALATHA\\Pictures\\0012.png"},{"dvdm","dubba","C:\\Users\\HEMALATHA\\Pictures\\0012.png"}};
    }
}
