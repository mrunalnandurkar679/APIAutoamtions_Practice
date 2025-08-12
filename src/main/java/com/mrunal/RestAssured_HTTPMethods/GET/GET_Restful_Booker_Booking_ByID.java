package com.mrunal.RestAssured_HTTPMethods.GET;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import static org.assertj.core.api.Assertions.*;
import org.testng.annotations.Test;

public class GET_Restful_Booker_Booking_ByID {

    RequestSpecification r;
    Response response;
    ValidatableResponse vr;

    @Test
    public void get_restful_booker_booking_ByID()
    {
        r = RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking");
        r.queryParam("?BookingID=3731");
        r.log().all();

        response = r.when().log().all().get();

        vr = response.then().log().all();
        vr.statusCode(200);



    }

}
