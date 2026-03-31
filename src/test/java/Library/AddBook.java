package Library;

import Commons.Utils;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static Library.LibraryPayloads.addBookRequestBody;
import static io.restassured.RestAssured.given;

public class AddBook {

    //First: Refreshing Code (Simple One)
//    @Test
//    public void addBookRequest() {
//        RestAssured.baseURI = "https://rahulshettyacademy.com/";
//        given().log().all()// To log all (requests and response)
////                .body(addBookRequestBody("RestAssured based on Java", "789"))
//                .body(addBookRequestBody("RestAssured based on Java", "123"))
//                .when().post("Library/Addbook.php")
//                .then().assertThat().statusCode(200)
////                .log().all();
//                .log().body();
//
//    }


    //Second: to get ID in response and store it in a variable
//    @Test
//    public void addBookRequest() {
//        RestAssured.baseURI = "https://rahulshettyacademy.com/";
//        String response = given().log().all() // To log all (requests and response)//
//                                 .body(addBookRequestBody("RestAssured based on Java", "123"))
//                                 .when().post("Library/Addbook.php")
//                                 .then().assertThat().statusCode(200)
//                                 .log().body().extract().response().asString();
//
//        JsonPath js = Utils.rawToJson(response); //Recall: This method returns JsonPath for easy querying
//
//        String bookId = js.getString("ID");
//        System.out.println("Book ID: " + bookId);
//        //The body in the response we want to parse
//        //{
//        //    "Msg": "successfully added",
//        //    "ID": " route 123"
//        //}
//
//    }


    //Third: What if we want to add 10 books on one time? "DataProvider" [Note the difference between Third and Fourth on using dataProvider]
//    @Test(dataProvider = "bookData")
//
//    public void addBookRequest(String courseName, String aisle)
//    {
//        RestAssured.baseURI = "https://rahulshettyacademy.com/";
//        String response = given().log().all() // To log all (requests and response)
//                .body(addBookRequestBody(courseName, aisle))
//                .when().post("Library/Addbook.php")
//                .then().assertThat().statusCode(200)
//                .log().body().extract().response().asString();
//
//        JsonPath js = Utils.rawToJson(response);
//
//        String bookId = js.getString("ID");
//        System.out.println("Book ID: " + bookId);
//
//    }
//
//
////To take the books data as raw data using DataProvider method
//    @DataProvider(name = "bookData")
//    public Object[][] getBookData() //a method with 2-dimensional array for 1.the bookName and 2.aisle
//    {
//        return new Object[][]{
//                {"Java", "012"},
//                {"Python", "013"},
//                {"C#", "014"},
//                {"JS", "015"}
//        };
//    }


    //Fourth: dataProvider ---> @DataProvider instead of @DataProvider(name = "bookData")
    // So, @Test(dataProvider = "getBookData") instead of @Test(dataProvider = "bookData")

    @Test(dataProvider = "getBookData")

    public void addBookRequest(String courseName, String aisle)
    {
        RestAssured.baseURI = "https://rahulshettyacademy.com/";
        String response = given().log().all() // To log all (requests and response)
                .body(addBookRequestBody(courseName, aisle))
                .when().post("Library/Addbook.php")
                .then().assertThat().statusCode(200)
                .log().body().extract().response().asString();

        JsonPath js = Utils.rawToJson(response);

        String bookId = js.getString("ID");
        System.out.println("Book ID: " + bookId);

    }


    //To take the books data as raw data using DataProvider method
    @DataProvider
    public Object[][] getBookData() //a method with 2-dimensional array for 1.the bookName and 2.aisle
    {
        return new Object[][]{
                {"Java", "012"},
                {"Python", "013"},
                {"C#", "014"},
                {"JS", "015"}
        };
    }

}
