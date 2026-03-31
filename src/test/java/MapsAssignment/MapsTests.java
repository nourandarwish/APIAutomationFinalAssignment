package MapsAssignment;

import base.ParamsBuilder;
import base.RequestBuilder;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import java.io.File;

import static Payloads.MapsPayload.deletePlaceRequestBody;
import static Payloads.MapsPayload.updatePlaceRequestBody;
import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;
import static org.testng.Assert.assertEquals;

public class MapsTests {
    //This is an End-to-End Test that tests the full flow in one execution, fast and simple and great for Smoke Testing

    String newAddress = "10 Street of bartenders"; //Global Variable to be used globally across the class
    String key = "qaclick123";

    // 1. Without Mapping (To add only one query param dynamically)

//    @Test
//    public void testMapAPI()
//    {
////        RestAssured.baseURI = "https://rahulshettyacademy.com/";
//
//        String baseURL = "https://rahulshettyacademy.com/";
//        baseURI = baseURL;
////        RestAssured.baseURI = baseURL;
//
//        File jsonFile = new File("src/test/resources/addPlace.json"); //To read from a JSON file instead of using PayLoad class
//
//
//        //Add Place "Post Request":
//        String addPlaceResponse = given().log().all()
//                .spec(RequestBuilder.buildRequest(key))
//                .body(jsonFile) //To read from a JSON file instead of using PayLoad class
//                .when().post("maps/api/place/add/json")
//                .then().assertThat().statusCode(200)
////                .then().assertThat().statusCode(20) //To test failure
////                .time(org.hamcrest.Matchers.lessThan(10000L)) //To check response time to be less than 10ms
//                .contentType("application/json")
//                .assertThat().body("scope", equalTo("APP"))
//                .body("status", equalTo("OK"))
////                .log().all();
//                .log().body() // ---> json
//                .extract().response().asString(); // --->String "parsing response as JSON to String"
//
//        System.out.println(addPlaceResponse);
//
//        //Extract place_id from the response:
//        JsonPath js = new JsonPath(addPlaceResponse);
//        String placeID = js.getString("place_id");
//        System.out.println("Place ID: " + placeID);
//        assertEquals(placeID.isEmpty(), false, "Place ID should not be empty");
//
////        String newAddress = "10 Street of bartenders";
//
//        //Commenting from line 61 to line 116 to check reading from the JSON file to prevent updating the place using update request
//        //Update place using PUT request:
//        given().spec(RequestBuilder.buildRequest(key))
//                .body(updatePlaceRequestBody(placeID, newAddress))
//                .when().put("maps/api/place/update/json")
//                .then().assertThat().statusCode(200)
////                .time(org.hamcrest.Matchers.lessThan(10000L)) //To check response time to be less than 10ms
//                .contentType("application/json")
//                .assertThat().body("msg", equalTo("Address successfully updated"));
////                .log().all();
////                .extract().response().asString(); //hamcrest package "However, no need to parse here"
//
//        //Get place to verify the update "the update done using PUT request (The previous request)":
//        String getPlaceResponse = given()
//                .spec(RequestBuilder.buildRequest(key))
//                .queryParam("place_id", placeID)
////                .header("Content-Type","application/json") //This line is helpful in case it's not JSON
//                .when().get("maps/api/place/get/json")
//                .then().assertThat().statusCode(200)
////                .time(org.hamcrest.Matchers.lessThan(10000L)) //To check response time to be less than 10ms
//                .contentType("application/json")
//                .body("address", equalTo(newAddress))
//                .extract().response().asString();
//
//        //Mix and Match between RESTAssured Hard Assertion and testNG Assertion
//        System.out.println(getPlaceResponse);
//        js = new JsonPath(getPlaceResponse);
//        String actualAddress = js.getString("address");
//        assertEquals(actualAddress, newAddress, "Address does not match");
////        assertEquals(actualAddress, "newAddress", "Address does not match"); //To test the failure
//
//
//        //Delete place using Delete request:
//        given()
//                .spec(RequestBuilder.buildRequest(key))
//                .body(deletePlaceRequestBody(placeID))
//                .when().delete("maps/api/place/delete/json")
//                .then().assertThat().statusCode(200)
////                .time(org.hamcrest.Matchers.lessThan(10000L)) //To check response time to be less than 10ms
//                .contentType("application/json")
////                .then().assertThat().statusCode(20) //To test the failure
//                .assertThat().body("status", equalTo("OK"));
////                 .assertThat().body("status", equalTo("O")); //To test the failure
////                .log().all();
//
//
//        //Try to get the deleted place "Verify Delete":
//        String deleteCheckResponse = given()
//                .spec(RequestBuilder.buildRequest(key))
//                .queryParam("place_id", placeID)
//                .when().get("maps/api/place/get/json")
//                .then().assertThat().statusCode(404)
////                .time(org.hamcrest.Matchers.lessThan(10000L)) //To check response time to be less than 10ms
//                .contentType("application/json")
////                .then().assertThat().statusCode(200) //To trigger failure
//                .extract().response().asString();
//
//        System.out.println(deleteCheckResponse);
//
//    }
//}

//    2. With Mapping

@Test
public void testMapAPI() {

//        RestAssured.baseURI = "https://rahulshettyacademy.com/";
    String baseURL = "https://rahulshettyacademy.com/";
    baseURI = baseURL;
//        RestAssured.baseURI = baseURL;

    File jsonFile = new File("src/test/resources/addPlace.json"); //To read from a JSON file instead of using PayLoad class


    //Add Place "Post Request":
    String addPlaceResponse = given().log().all()
            .spec(RequestBuilder.buildRequest(ParamsBuilder.withKey(key)))
            .body(jsonFile) //To read from a JSON file instead of using PayLoad class
            .when().post("maps/api/place/add/json")
            .then().assertThat().statusCode(200)
//                .then().assertThat().statusCode(20) //To test failure
//                .time(org.hamcrest.Matchers.lessThan(10000L)) //To check response time to be less than 10ms
            .contentType("application/json")
            .assertThat().body("scope", equalTo("APP"))
            .body("status", equalTo("OK"))
//                .log().all();
            .log().body() // ---> json
            .extract().response().asString(); // --->String "parsing response as JSON to String"

    System.out.println(addPlaceResponse);

    //Extract place_id from the response:
    JsonPath js = new JsonPath(addPlaceResponse);
    String placeID = js.getString("place_id");
    System.out.println("Place ID: " + placeID);
    assertEquals(placeID.isEmpty(), false, "Place ID should not be empty");

//        String newAddress = "10 Street of bartenders";

    //Commenting from line 61 to line 116 to check reading from the JSON file to prevent updating the place using update request
    //Update place using PUT request:
    given().spec(RequestBuilder.buildRequest(ParamsBuilder.withKey(key)))
            .body(updatePlaceRequestBody(placeID, newAddress))
            .when().put("maps/api/place/update/json")
            .then().assertThat().statusCode(200)
//                .time(org.hamcrest.Matchers.lessThan(10000L)) //To check response time to be less than 10ms
            .contentType("application/json")
            .assertThat().body("msg", equalTo("Address successfully updated"));
//                .log().all();
//                .extract().response().asString(); //hamcrest package "However, no need to parse here"

    //Get place to verify the update "the update done using PUT request (The previous request)":
    String getPlaceResponse = given()
            .spec(RequestBuilder.buildRequest(ParamsBuilder.withKeyAndPlaceId(key, placeID)))
//                .header("Content-Type","application/json") //This line is helpful in case it's not JSON
            .when().get("maps/api/place/get/json")
            .then().assertThat().statusCode(200)
//                .time(org.hamcrest.Matchers.lessThan(10000L)) //To check response time to be less than 10ms
            .contentType("application/json")
            .body("address", equalTo(newAddress))
            .extract().response().asString();

    //Mix and Match between RESTAssured Hard Assertion and testNG Assertion
    System.out.println(getPlaceResponse);
    js = new JsonPath(getPlaceResponse);
    String actualAddress = js.getString("address");
    assertEquals(actualAddress, newAddress, "Address does not match");
//        assertEquals(actualAddress, "newAddress", "Address does not match"); //To test the failure


    //Delete place using Delete request:
    given()
            .spec(RequestBuilder.buildRequest(ParamsBuilder.withKey(key)))
            .body(deletePlaceRequestBody(placeID))
            .when().delete("maps/api/place/delete/json")
            .then().assertThat().statusCode(200)
//                .time(org.hamcrest.Matchers.lessThan(10000L)) //To check response time to be less than 10ms
            .contentType("application/json")
//                .then().assertThat().statusCode(20) //To test the failure
            .assertThat().body("status", equalTo("OK"));
//                 .assertThat().body("status", equalTo("O")); //To test the failure
//                .log().all();


    //Try to get the deleted place "Verify Delete":
    String deleteCheckResponse = given()
            .spec(RequestBuilder.buildRequest(ParamsBuilder.withKeyAndPlaceId(key, placeID)))
            .when().get("maps/api/place/get/json")
            .then().assertThat().statusCode(404)
//                .time(org.hamcrest.Matchers.lessThan(10000L)) //To check response time to be less than 10ms
            .contentType("application/json")
//                .then().assertThat().statusCode(200) //To trigger failure
            .extract().response().asString();

    System.out.println(deleteCheckResponse);

}


}
