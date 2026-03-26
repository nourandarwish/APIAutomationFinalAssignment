package Commons;

import io.restassured.path.json.JsonPath;

public class Utils {

    //This method takes a raw JSON response as a string and converts it into a jsonPath object for easy querying

    public static JsonPath rawToJson(String response)
    {
        JsonPath js = new JsonPath(response);
        return js;
    }
}
