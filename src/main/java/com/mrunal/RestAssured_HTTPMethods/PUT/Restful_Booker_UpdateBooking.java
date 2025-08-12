package com.mrunal.RestAssured_HTTPMethods.PUT;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class Restful_Booker_UpdateBooking {

    RequestSpecification r;
    Response response;
    ValidatableResponse vr;

    @Test
    public void update_booking()
    {
        // Need booking ID
        //need auth
        //Need payload

        int bookingId = 2463;
        String auth = "b239ac285b1a977";
        String payload = "{\n" +
                "    \"firstname\" : \"test\",\n" +
                "    \"lastname\" : \"team\",\n" +
                "    \"totalprice\" : 111,\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2018-01-01\",\n" +
                "        \"checkout\" : \"2019-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Breakfast\"\n" +
                "}";

        r = RestAssured.given();
        r.contentType(ContentType.JSON);
        r.accept("application/json");
        r.cookie("token", auth);
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking/"+bookingId);
        r.body(payload).log().all();

        response = r.when().log().all().put();

        vr = response.then().log().all();
        vr.statusCode(200);


    }




}
