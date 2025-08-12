package com.mrunal.Sample.Ex_01;

import io.restassured.RestAssured;

public class APITesting_Lab01 {

    public static void main(String[] args) {
        RestAssured.given()
                .baseUri("https://restful-booker.herokuapp.com")
                .basePath("/ping")
                .when().log().all().get()
                .then().log().all().statusCode(201);
    }
}
