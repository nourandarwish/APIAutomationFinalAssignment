package base;

import java.util.HashMap;
import java.util.Map;

public class ParamsBuilder {

    // Only key as a query param
    public static Map<String, String> withKey(String key) {
        Map<String, String> params = new HashMap<>();
        params.put("key", key);
        return params;
    }

    // (key + place_id) as query params
    public static Map<String, String> withKeyAndPlaceId(String key, String placeId) {
        Map<String, String> params = new HashMap<>();
        params.put("key", key);
        params.put("place_id", placeId);
        return params;
    }

//    // Fully dynamic
//    public static Map<String, String> custom(Map<String, String> params) {
//        return params;
//    }
}
