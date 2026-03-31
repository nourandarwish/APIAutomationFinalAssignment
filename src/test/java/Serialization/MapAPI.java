package Serialization;

import Pojo.maps.Location;
import Pojo.maps.PlaceDetails;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static Payloads.MapsPayload.addPlaceRequestBody;
import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.codehaus.groovy.runtime.InvokerHelper.asList;
import static org.hamcrest.core.IsEqual.equalTo;
import static org.testng.Assert.assertEquals;

public class MapAPI {

    @Test
    public void testMapAPI() {
        RestAssured.baseURI = "https://rahulshettyacademy.com/";
//        String baseURL = "https://rahulshettyacademy.com/";
//        RestAssured.baseURI = baseURL;


        PlaceDetails pl = new PlaceDetails();
//        List<String> types = new ArrayList<>();
//        types.add("shoe park");
//        types.add("shop");
//        pl.setTypes(types);
        Location l = new Location();

        pl.setAccuracy(50);
        pl.setAddress("29, side layout, cohen 09");
        pl.setLanguage("French-IN");
        pl.setName("Frontline house");
        pl.setPhoneNumber("(+91) 983 893 3937");
        pl.setTypes(List.of("shoe park", "shop"));
        pl.setWebsite("http://google.com");
        l.setLat(-38.383494);
        l.setLng(33.427362);
        pl.setLocation(l);

        //Note, here we use setters only and we don't use getters


        //Add Place "Post Request":
        String addPlaceResponse = given().log().all().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(pl)
                .when().post("maps/api/place/add/json")
                .then().assertThat().statusCode(200)
                .contentType("application/json")
                .assertThat().body("scope", equalTo("APP"))
                .body("status", equalTo("OK"))
//                .log().all();
                .log().body() // ---> json
                .extract().response().asString(); // --->String "parsing response as JSON to String"

        System.out.println(addPlaceResponse);


    }
}

//Sample Body:
//{
//        "location": {
//        "lat": -38.383494,
//        "lng": 33.427362
//        },
//        "accuracy": 50,
//        "name": "Frontline house",
//        "phone_number": "(+91) 983 893 3937",
//        "address": "29, side layout, cohen 09",
//        "types": [
//        "shoe park",
//        "shop"
//        ],
//        "website": "http://google.com",
//        "language": "French-IN"
//        }



