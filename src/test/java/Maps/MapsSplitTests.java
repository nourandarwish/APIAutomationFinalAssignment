package Maps;

import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static Payloads.MapsPayload.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.core.IsEqual.equalTo;
import static org.testng.Assert.assertEquals;

public class MapsSplitTests {

    //Making Split Tests for each request is more powerful to test each request independently, debug easily and matche real-world test design

    String newAddress = "10 Street of bartenders"; //Global Variable to be used globally across the class
    String key = "qaclick123";
    String baseURL = "https://rahulshettyacademy.com/";

    String placeID; //Shared across tests

    @Test
    public void testAddPlace()
    {
        baseURI = baseURL;

        //Add Place "Post Request":
        String addPlaceResponse = given().queryParam("key", key)
                .header("Content-Type","application/json")
                .body(addPlaceRequestBody())
                .when().post("maps/api/place/add/json")
                .then().assertThat().statusCode(200)
                .contentType("application/json")
                .assertThat().body("scope", equalTo("APP"))
                .body("status", equalTo("OK"))
                .extract().response().asString();

        System.out.println(addPlaceResponse);

        //Extract place_id from the response:
        JsonPath js = new JsonPath(addPlaceResponse);
        placeID = js.getString("place_id");
        System.out.println("Place ID: " + placeID);
        assertEquals(placeID.isEmpty(), false, "Place ID should not be empty");
    }

    @Test(dependsOnMethods = "testAddPlace")
    public void testUpdatePlace()
    {
        //Update place using PUT request:
        given().queryParam("key", key)
                .header("Content-Type","application/json")
                .body(updatePlaceRequestBody(placeID, newAddress))
                .when().put("maps/api/place/update/json")
                .then().assertThat().statusCode(200)
                .contentType("application/json")
                .assertThat().body("msg", equalTo("Address successfully updated"));
    }

    @Test(dependsOnMethods = "testUpdatePlace")
    public void testGetPlace()
    {
        //Get place to verify the update:
        String getPlaceResponse = given().queryParam("key", key)
                .queryParam("place_id", placeID)
                .when().get("maps/api/place/get/json")
                .then().assertThat().statusCode(200)
                .contentType("application/json")
                .body("address", equalTo(newAddress))
                .extract().response().asString();

        System.out.println(getPlaceResponse);

        JsonPath js = new JsonPath(getPlaceResponse);
        String actualAddress = js.getString("address");
        assertEquals(actualAddress, newAddress, "Address does not match");
    }

    @Test(dependsOnMethods = "testGetPlace")
    public void testDeletePlace()
    {
        //Delete place using Delete request:
        given().queryParam("key", key)
                .header("Content-Type","application/json")
                .body(deletePlaceRequestBody(placeID))
                .when().delete("maps/api/place/delete/json")
                .then().assertThat().statusCode(200)
                .contentType("application/json")
                .assertThat().body("status", equalTo("OK"));
    }

    @Test(dependsOnMethods = "testDeletePlace")
    public void testVerifyDelete()
    {
        //Try to get the deleted place "Verify Delete":
        String deleteCheckResponse = given().queryParam("key", key)
                .queryParam("place_id", placeID)
                .when().get("maps/api/place/get/json")
                .then().assertThat().statusCode(404)
                .contentType("application/json")
                .extract().response().asString();

        System.out.println(deleteCheckResponse);
    }
}
