package com.mrunal.RestAssured_HTTPMethods.POST;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;
import static  org.assertj.core.api.Assertions.*;

import java.util.Random;

public class Restful_Booker_CreteBooking {

    RequestSpecification r;
    Response response;
    ValidatableResponse vr;

    @Test
    public void create_booking()
    {
                String payload = "{\n" +
                "  \"firstname\" : \"Team\",\n" +
                "\"lastname\" : \"Nandurkar\",\n" +
                "  \"totalprice\" : 111,\n" +
                "  \"depositpaid\" : true,\n" +
                "  \"additionalneeds\" : \"Breakfast\",\n" +
                "  \"bookingdates\" : {\n" +
                "    \"checkin\" : \"2013-02-25\",\n" +
                "    \"checkout\" : \"2014-10-25\"\n" +
                "  }\n" +
                "}";
        r = RestAssured.given();
        r.baseUri("https://restful-booker.herokuapp.com");
        r.basePath("/booking");
        r.contentType("application/json");
        r.body(payload).log().all();

        response = r.when().log().all().post();
        vr = response.then().log().all();
        vr.statusCode(200);

        Integer bookingID = vr.extract().path("bookingid");
        String firstName = vr.extract().path("booking.firstname");
        String LastName = vr.extract().path("booking.lastname");
        Boolean Isdepositpaid = vr.extract().path("booking.depositpaid");
        //String price= vr.extract().path("booking.totalprice");

        Assert.assertNotNull(bookingID);
        Assert.assertEquals(firstName, "Team");


    }

}
