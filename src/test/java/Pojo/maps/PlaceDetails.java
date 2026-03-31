package Pojo.maps;

import java.util.List;

public class PlaceDetails {


    private Location location;
    private int accuracy;
    private String name;
    private String phoneNumber;
    private String address;
    private List<String> types;
    private String website;
    private String language;

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public int getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(int accuracy) {
        this.accuracy = accuracy;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<String> getTypes() {
        return types;
    }

    public void setTypes(List<String> types) {
        this.types = types;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }



}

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
//        "Software",
//        "Testing"
//        ],
//        "website": "http://google.com",
//        "language": "French-IN"
//        }
