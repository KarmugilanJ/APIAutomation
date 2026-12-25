package com.apiautomation;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class sumValidation {
    @Test
    public void sumOfCourse() {
        JsonPath js = new JsonPath(payload.teamRuns());
        int playercount = js.getInt("players.size()");
        System.out.println(playercount);

        int totalRuns = js.getInt("Team.TotalRuns");
        System.out.println(totalRuns);

        String firstPlayerName = js.getString("players[0].player");
        System.out.println(firstPlayerName);
        int totalWickets = 0;
        int totalRunsAll = 0;
        for (int playerIndex = 0; playerIndex < playercount; playerIndex++) {
            System.out.println(js.get("players[" + playerIndex + "].player").toString());
            System.out.println(js.getInt("players[" + playerIndex + "].runs"));
            totalWickets += js.getInt("players[" + playerIndex + "].wickets");
            totalRunsAll += js.getInt("players[" + playerIndex + "].runs");
        }
        System.out.println("Total wickets: " + totalWickets);
        System.out.println("Total runs:  " + totalRunsAll);
        Assert.assertEquals(totalRunsAll, totalRuns);
    }
}