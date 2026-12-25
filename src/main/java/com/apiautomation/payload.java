package com.apiautomation;

public final class payload {
    private payload() {
    }

    public static String Addplace() {
        return "{\r\n" +
                "  \"location\": {\r\n" +
                "    \"lat\": -38.383494,\r\n" +
                "    \"lng\": 33.427362\r\n" +
                "  },\r\n" +
                "  \"accuracy\": 50,\r\n" +
                "  \"name\": \"Exit house\",\r\n" +
                "  \"phone_number\": \"(+91) 983 893 3937\",\r\n" +
                "  \"address\": \"29, side layout, cohen 09\",\r\n" +
                "  \"types\": [\r\n" +
                "    \"shoe park\",\r\n" +
                "    \"shop\"\r\n" +
                "  ],\r\n" +
                "  \"website\": \"http://google.com\",\r\n" +
                "  \"language\": \"French-IN\"\r\n" +
                "}\r\n";
    }
    public static String Updateplace() {
       return "Entry";
    }
     public static String teamRuns() {
        return"{\r\n" + //
                        "  \"Team\": {\r\n" + //
                        "    \"TotalRuns\": 135,\r\n" + //
                        "    \"Name\": \"CSK\"\r\n" + //
                        "  },\r\n" + //
                        "  \"players\": [\r\n" + //
                        "    {\r\n" + //
                        "      \"player\": \"Dhoni\",\r\n" + //
                        "      \"runs\": 50,\r\n" + //
                        "      \"wickets\": 6\r\n" + //
                        "    },\r\n" + //
                        "    {\r\n" + //
                        "      \"player\": \"Rohit\",\r\n" + //
                        "      \"runs\": 40,\r\n" + //
                        "      \"wickets\": 4\r\n" + //
                        "    },\r\n" + //
                        "    {\r\n" + //
                        "      \"player\": \"Kohli\",\r\n" + //
                        "      \"runs\": 45,\r\n" + //
                        "      \"wickets\": 10\r\n" + //
                        "    }\r\n" + //
                        "  ]\r\n" + //
                        "}";

     }
     public static String addBook(String ibsn,String aisle) {
       return "{\r\n" + //
                      "\r\n" + //
                      "\"name\":\"Learn Appium Automation with Java\",\r\n" + //
                      "\"isbn\":\""+ibsn+"\",\r\n" + //
                      "\"aisle\":\""+aisle+"\",\r\n" + //
                      "\"author\":\"John foe\"\r\n" + //
                      "}\r\n" + //
                      "";

     }
      public static String createTicketJira(String summary,String description) {
       return "{\r\n" + //
                    "    \"fields\": {\r\n" + //
                    "        \"project\": {\r\n" + //
                    "            \"key\": \"SCRUM\"\r\n" + //
                    "        },\r\n" + //
                    "        \"summary\": \""+summary+"\",\r\n" + //
                    "        \"description\": {\r\n" + //
                    "            \"type\": \"doc\",\r\n" + //
                    "            \"version\": 1,\r\n" + //
                    "            \"content\": [\r\n" + //
                    "                {\r\n" + //
                    "                    \"type\": \"paragraph\",\r\n" + //
                    "                    \"content\": [\r\n" + //
                    "                        {\r\n" + //
                    "                            \"type\": \"text\",\r\n" + //
                    "                            \"text\": \""+description+"\"\r\n" + //
                    "                        }\r\n" + //
                    "                    ]\r\n" + //
                    "                }\r\n" + //
                    "            ]\r\n" + //
                    "        },\r\n" + //
                    "        \"issuetype\": {\r\n" + //
                    "            \"name\": \"Bug\"\r\n" + //
                    "        }\r\n" + //
                    "    }\r\n" + //
                    "}\r\n" + //
                    "";
      }

}
