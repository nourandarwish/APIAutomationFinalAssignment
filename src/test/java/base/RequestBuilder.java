package base;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class RequestBuilder {
    //Without Mapping (To add only one query param dynamically)

//    public static RequestSpecification buildRequest(String key)
//    {
//        return new RequestSpecBuilder()
//                .setBaseUri("https://rahulshettyacademy.com/")
//                .addQueryParam("key", key)
//                .setContentType("application/json")
//                .build();
//    }

    //With Mapping
    public static RequestSpecification buildRequest(Map<String, String> queryParams) {

        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com/")
                .setContentType("application/json");

        // To add all query params dynamically
        if (queryParams != null) {
            builder.addQueryParams(queryParams);
        }

        return builder.build();
    }



}



