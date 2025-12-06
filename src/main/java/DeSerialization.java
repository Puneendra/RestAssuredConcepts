import PojoClasess.AddLocation;
import PojoClasess.LocationDetails;
import PojoClasess.PlaceResponce;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DeSerialization
{
    public static void main(String[] args) {

        RestAssured.baseURI = "https://rahulshettyacademy.com";
        AddLocation location1 = new AddLocation();
        LocationDetails locationaobj = new LocationDetails();

        locationaobj.setLat(-38.383494);
        locationaobj.setLng(33.427362);
        location1.setLocation(locationaobj);


        location1.setAccuracy(50);
        location1.setName("Puneendra");
        location1.setPhone_number("7337238146");
        location1.setAddress("Puneendra from hyderabad");


        List<String>  types = new ArrayList<>();
        types.add("Temple");
        types.add("Naidu street ");
        location1.setTypes(types);

        location1.setWebsite("http://google.com");
        location1.setLanguage("Telugu");

        System.out.println(location1);

        PlaceResponce PlaceResponceaobj  =
                given()
                        .log().all()
                        .queryParam("key", "qaclick123")
                        .header("Content-Type", "application/json")

                        .body(location1)//-------------------->

                        .when()
                        .post("/maps/api/place/add/json")

                        .then()
                        .log().all()
                        .assertThat().statusCode(200)
                        .body("status", equalTo("OK"))
                        .body("scope", equalTo("APP"))
                        .header("Connection", "Keep-Alive")
                        .extract().as(PlaceResponce.class);






        System.out.println(PlaceResponceaobj.getStatus());
        System.out.println("----------------------------------");
        System.out.println(PlaceResponceaobj.getPlace_id());
        System.out.println("----------------------------------");
        System.out.println(PlaceResponceaobj.getScope());
        System.out.println("----------------------------------");
        System.out.println(PlaceResponceaobj.getReference());
        System.out.println("----------------------------------");
        System.out.println(PlaceResponceaobj.getId());
        System.out.println("----------------------------------");
    //take this payload create String fields for POJO class


    }
}
