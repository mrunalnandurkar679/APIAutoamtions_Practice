package com.mrunal.RestAssured_HTTPMethods.PATCH;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class Restful_Booker_ChangeName {

    RequestSpecification r;
    Response response;
    ValidatableResponse vr;

    @Test
    public void change_name()
    {
        int booking= 2463;
        String token = "b688616d6d66ed2";
        String payload = "{\n" +
                "    \"firstname\" : \"kiwi\",\n" +
                "    \"lastname\" : \"team\"\n" +
                "}";

        r = RestAssured.given();
        r.contentType(ContentType.JSON);
        r.accept("JSON");
        r.cookie("token", token);
        System.out.print(r.baseUri("https://restful-booker.herokuapp.com"));
        System.out.print(r.basePath("/booking/"+booking));
        r.body(payload).log().all();
        r.given().log().all();

        response = r.when().log().all().patch();

        vr = response.then().log().all();
        vr.statusCode(200);


    }
}
