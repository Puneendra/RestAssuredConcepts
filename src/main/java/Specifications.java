import PojoClasess.AddLocation;
import PojoClasess.LocationDetails;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class Specifications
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

        RequestSpecification aobj = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addQueryParam("key", "qaclick123")
                .setContentType(ContentType.JSON).build();

        RequestSpecification requetaobj = given().spec(aobj).body(location1);


        ResponseSpecification responseaobj = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON).build();


        String responseResult =responseaobj
                        

                        .when()
                        .post("/maps/api/place/add/json")

                        .then().spec(responseaobj)
                        .log().all().extract().asString();



        System.out.println("Response: " + responseResult);

        JsonPath js = new JsonPath(responseResult);
        String id = js.getString("id");
        String placeid = js.getString("place_id");

        System.out.println("ID: " + id);
        System.out.println("Place ID: " + placeid);




    }
}
