import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import static io.restassured.RestAssured.given;
import static javax.swing.UIManager.getString;
import static org.hamcrest.Matchers.equalTo;

public class FirstRestAssuredCode {

    public static void main(String[] args) {

        RestAssured.baseURI = "https://rahulshettyacademy.com";


        String responseResult =
                given()
                        .log().all()
                        .queryParam("key", "qaclick123")
                        .header("Content-Type", "application/json")
                        .body("{\n" +
                                "  \"location\": {\n" +
                                "    \"lat\": -38.383494,\n" +
                                "    \"lng\": 33.427362\n" +
                                "  },\n" +
                                "  \"accuracy\": 50,\n" +
                                "  \"name\": \"Frontline house\",\n" +
                                "  \"phone_number\": \"(+91) 983 893 3937\",\n" +
                                "  \"address\": \"29, side layout, cohen 09\",\n" +
                                "  \"types\": [\n" +
                                "    \"shoe park\",\n" +
                                "    \"shop\"\n" +
                                "  ],\n" +
                                "  \"website\": \"http://google.com\",\n" +
                                "  \"language\": \"French-IN\"\n" +
                                "}")
                        .when()
                        .post("/maps/api/place/add/json")

                                  .then()
                        .log().all()
                        .assertThat().statusCode(200)
                        .body("status", equalTo("OK"))
                        .body("scope", equalTo("APP"))
                        .header("Connection", "Keep-Alive")
                        .extract()
                        .asString();

        System.out.println("Response: " + responseResult);

        JsonPath js = new JsonPath(responseResult);
        String id = js.getString("id");
        String placeid = js.getString("place_id");

        System.out.println("ID: " + id);
        System.out.println("Place ID: " + placeid);


        //updating the address

        String update = "P.savaram";
                given().log().all()
                        .queryParam("key", "qaclick123")
                        .header("Content-Type", "application/json")
                        .body("{\n" +
                                "\"place_id\":\""+placeid+"\",\n" +
                                "\"address\":\""+update+"\",\n" +
                                "\"key\":\"qaclick123\"\n" +
                                "}\n")


                        .when().put("/maps/api/place/update/json")


                        .then()
                        .log().all()
                        .assertThat().statusCode(200)
                        .body("msg",equalTo("Address successfully updated"));

                        //validate address correctly or not
       String callingAddress=  given().log().all()
                .queryParam("key", "qaclick123").queryParam("place_id", placeid)
                .header("Content-Type", "application/json")

               .when()
                .get("/maps/api/place/get/json")

                .then().assertThat().statusCode(200).extract().asString();
        System.out.println("API response after GET===============================================================");
        System.out.println(callingAddress);

        JsonPath js2= new JsonPath(callingAddress);
     String  ActualAddress=   js2.getString("address");
        System.out.println("Actual address from get is---->"+ActualAddress);
        Assert.assertEquals(ActualAddress,update,"Address is is not updated  successfully ");




     }
}
