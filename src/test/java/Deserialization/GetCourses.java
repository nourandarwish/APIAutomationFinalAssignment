package Deserialization;

import Commons.Utils;
import Pojo.InstructorCourses.Instructor;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetCourses {

    //First: Simple Code:

//    @BeforeMethod
//    public void beforeMethod() {
//        RestAssured.baseURI = "https://rahulshettyacademy.com/";
//    }

//    @Test
//    public void GenerateToken() {
//        //Note: Here we are taking data from "form-data" not from "raw(raw data)" [Use formParams()]
//        String response = given().formParams(
//                        "client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com",
//                        "client_secret", "erZOWM9g3UtwNRj340YYaK_W",
//                        "grant_type", "client_credentials",
//                        "scope", "trust")
//                .when().post("oauthapi/oauth2/resourceOwner/token")
//                .then().log().all().assertThat().statusCode(200)
//                .extract().response().asString();
//
//        JsonPath js = Utils.rawToJson(response);
//        String accessToken = js.getString("access_token");
//
//        System.out.println("Access Token: " + accessToken);
//    }

    //Second: to get Course Details using Access Token 1:

//    @BeforeMethod
//    public void beforeMethod()
//    {
//        RestAssured.baseURI = "https://rahulshettyacademy.com/";
//    }

//    public String GenerateToken() {
//        //Note: Here we are taking data from "form-data" not from "raw(raw data)" [Use formParams()]
//        String response = given().formParams(
//                        "client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com",
//                        "client_secret", "erZOWM9g3UtwNRj340YYaK_W",
//                        "grant_type", "client_credentials",
//                        "scope", "trust")
//                .when().post("oauthapi/oauth2/resourceOwner/token")
//                .then().log().all().assertThat().statusCode(200)
//                .extract().response().asString();
//
//        JsonPath js = Utils.rawToJson(response);
//        String accessToken = js.getString("access_token");
//
//        return accessToken;
//        //System.out.println("Access Token: " + accessToken);
//    }
//
//
//    @Test
//    public void GetCoursesDetails() {
//        given().queryParam("access_token", GenerateToken())
//                .when().get("oauthapi/getCourseDetails")
//                .then().assertThat().statusCode(401)
//                .log().all();

//    }

    //Third: to get Course Details using Access Token 2 : Using accessToken as a private global variable "private String accessToken;"

//    private String accessToken;
//
//    @BeforeMethod
//    public void beforeMethod()
//    {
//        RestAssured.baseURI = "https://rahulshettyacademy.com/";
//    }
//
//    public void GenerateToken() {
//        //Note: Here we are taking data from "form-data" not from "raw(raw data)" [Use formParams()]
//        String response = given().formParams(
//                        "client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com",
//                        "client_secret", "erZOWM9g3UtwNRj340YYaK_W",
//                        "grant_type", "client_credentials",
//                        "scope", "trust")
//                .when().post("oauthapi/oauth2/resourceOwner/token")
//                .then().log().all().assertThat().statusCode(200)
//                .extract().response().asString();
//
//        JsonPath js = Utils.rawToJson(response);
//        accessToken = js.getString("access_token");
//
//        System.out.println("Access Token: " + accessToken);
//    }
//
//
//    @Test
//    public void GetCoursesDetails() {
//         GenerateToken(); //Calling GenerateToken() inside the test
//         given().queryParam("access_token", accessToken)
//                .when().get("oauthapi/getCourseDetails")
//                .then().assertThat().statusCode(401)
//                .log().all();
//    }

    //Fourth: Putting the Token Generation in BeforeMethod and commenting the BeforeMethod above (But needs some modifications)
//    @BeforeMethod
//    public void beforeMethod() {
//        RestAssured.baseURI = "https://rahulshettyacademy.com/";
//        //Note: Here we are taking data from "form-data" not from "raw(raw data)" [Use formParams()]
//        String response = given().formParams(
//                        "client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com",
//                        "client_secret", "erZOWM9g3UtwNRj340YYaK_W",
//                        "grant_type", "client_credentials",
//                        "scope", "trust")
//                .when().post("oauthapi/oauth2/resourceOwner/token")
//                .then().log().all().assertThat().statusCode(200)
//                .extract().response().asString();
//
//        JsonPath js = Utils.rawToJson(response);
//        accessToken = js.getString("access_token");
//
//        System.out.println("Access Token: " + accessToken);
//
//    }
//
//    @Test
//    public void GetCoursesDetails() {
//        given().queryParam("access_token", accessToken)
//                .when().get("oauthapi/getCourseDetails")
//                .then().assertThat().statusCode(401)
//                .log().all();
//    }

    //Fifth: Serialization and Deserialization:

    private String accessToken;

    @BeforeMethod
    public void beforeMethod() {
        RestAssured.baseURI = "https://rahulshettyacademy.com/";
    }

    public void GenerateToken() {
        //Note: Here we are taking data from "form-data" not from "raw(raw data)" [Use formParams()]
        String response = given().formParams(
                        "client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com",
                        "client_secret", "erZOWM9g3UtwNRj340YYaK_W",
                        "grant_type", "client_credentials",
                        "scope", "trust")
                .when().post("oauthapi/oauth2/resourceOwner/token")
                .then().log().all().assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath js = Utils.rawToJson(response);
        accessToken = js.getString("access_token");

        System.out.println("Access Token: " + accessToken);
    }

    @Test
    public void GetCoursesDetails() {
        GenerateToken();
        Instructor instructor = given().queryParam("access_token", accessToken)
                .when().get("oauthapi/getCourseDetails")
                .then().assertThat().statusCode(401)
                .log().all()
                .extract().response().as(Instructor.class);
        System.out.println(instructor); //returns a memory address

        System.out.println(instructor.getCourses().getWebAutomation().get(0).getCourseTitle());
        System.out.println(instructor.getCourses().getWebAutomation().get(0).getPrice());

        int numberOfCourses = instructor.getCourses().getApi().size();
        System.out.println("Number of API Courses is: " + numberOfCourses);

        for (int i = 0; i < numberOfCourses; i++) {
            String courseTitle = instructor.getCourses().getApi().get(i).getCourseTitle(); //Path to get courseTitle
            String coursePrice = instructor.getCourses().getApi().get(i).getPrice();

            if (courseTitle.equals("SoapUI Webservices testing"))
            {
//                Assert.assertTrue(coursePrice.equals("40"));
//                Assert.assertTrue(coursePrice.equals("50")); //To check failure
                Assert.assertEquals(coursePrice, "40");
//                Assert.assertEquals(coursePrice, "50"); //To check failure
                System.out.println("Price of course " + courseTitle + " is " + coursePrice);
                break;
            }

        }
    }

}





