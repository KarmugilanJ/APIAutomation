package com.apiautomation;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;

public class complexJSONParse {
     public static void main(String[] args) {
    JsonPath js = new JsonPath(payload.teamRuns());

    int playercount=js.getInt("players.size()");
    System.out.println(playercount);

     int totalRuns=js.getInt("Team.TotalRuns");
    System.out.println(totalRuns);

    String FirstPlayername=js.getString("players[0].player");
    System.out.println(FirstPlayername);
    int t=0;
    int totalRunsAll=0;
    for(int u=0;u<playercount;u++){
          System.out.println(js.get("players["+u+"].player").toString());
          System.out.println(js.getInt("players["+u+"].runs"));
          t=t+js.getInt("players["+u+"].wickets");
          totalRunsAll=totalRunsAll+js.getInt("players["+u+"].runs");
    }
    System.out.println("Total wickets: "+t);
    System.out.println("Total runs:  "+totalRunsAll);
    Assert.assertEquals(totalRunsAll, totalRuns);
     }
}
