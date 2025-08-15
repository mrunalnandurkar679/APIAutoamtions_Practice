package com.mrunal.RestAssured_HTTPMethods.GET;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;


import java.util.Scanner;

public class APITesting009_GET_NonBDDStyle {

    RequestSpecification r;
    Response response;
    ValidatableResponse vr;
    Scanner scan = new Scanner(System.in);
    String pinncode = scan.next();


    @Test
    public void get_pincodeDetails() {
        System.out.println("Test starting");
        r = RestAssured.given();
        r.baseUri("https://api.zippopotam.us");
        r.basePath("\"/IN/\" + pincode");
        r.mu

        response = r.when().log().all().get();

        vr = response.then().log().all();
        vr.statusCode(200);
    }

}
