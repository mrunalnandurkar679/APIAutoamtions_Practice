package com.mrunal.RestAssured_HTTPMethods.DELETE;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class Restful_Booker_DeleteEntry {

        RequestSpecification r ;
        Response response;
        ValidatableResponse vr;

        @Test
        public void delete_booking()
        {
            String token = "9c56ee99e48e1dd";
            String bookingID = "2463";
            r = RestAssured.given();
            r.contentType(ContentType.JSON);
            r.accept("application/json");
            r.cookie("token", token);
            r.baseUri("https://restful-booker.herokuapp.com");
            r.basePath("/booking/"+bookingID);
            r.log().all();

            response = r.when().log().all().delete();

            vr = response.then().log().all();
            vr.statusCode(200);

        }
    }



