package com.apiautomation;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.ReusableMethod;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class dynamicJSON {
    @Test(dataProvider="Thalapthy")
    public  void addBook(String ibsn,String aisle){
        RestAssured.baseURI="http://216.10.245.166";
       String bookAdded= given().header("Content-Type","application/json").body(payload.addBook(ibsn,aisle)).
        when().post("Library/Addbook.php").
        then().log().all().assertThat().statusCode(200).
        extract().response().asString();
        JsonPath js= ReusableMethod.rawToJson(bookAdded);
        System.out.println(js.get("ID").toString());
    }
    @DataProvider(name="Thalapthy")
    public Object[][] mulBooks(){
     return new Object[][] {{"Mersal","2017"},{"Beast","2022"},{"Leo","2023"}};
    }
}
