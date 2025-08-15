package com.mrunal.RestAssured_HTTPMethods.PayloadManagement.HasMAP;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;
import com.google.gson.Gson.*;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import static org.assertj.core.api.Assertions.*;



public class Manage_Payload_ByMAP {
    @Test
    public void RestAssured_Payload_Map()
        {
//        payload =  "booking": {
//        "firstname": "team",
//        "lastname": "apple",
//        "totalprice": 111,
//        "depositpaid": true,
//        "bookingdates": {
//            "checkin": "2013-02-25",
//            "checkout": "2014-10-25"
//        },
//        "additionalneeds": "Breakfast"
//    }
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("firstname", "team");
        payload.put("lastname", "apple");
        payload.put("totalprice", 111);
        payload.put("deposited", true);
        Map<String, Object> bookingdates = new LinkedHashMap<>();
        bookingdates.put("checkin", "2025-12-25");
        bookingdates.put( "checkout", "2025-12-30");
        payload.put("bookingdates", bookingdates);
        payload.put("additionalneeds","Breakfast");

        System.out.println(payload);

            Response response;
            RequestSpecification r;
            ValidatableResponse vr;

            r = RestAssured.given();
            r.baseUri("https://restful-booker.herokuapp.com");
            r.basePath("/booking");
            r.contentType(ContentType.JSON);
            r.body(payload).log().all();

            response = r.when().log().all().post();
            vr = response.then().log().all();

            String firstname = vr.extract().path("booking.firstname").toString();
            System.out.println(firstname);
            //vr.statusCode(200);
            assertThat("firstname").isEqualTo("team");

    }

}





