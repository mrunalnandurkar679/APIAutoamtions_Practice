package com.mrunal.RestAssured_HTTPMethods.POST;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import static org.assertj.core.api.Assertions.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;


public class Restful_Booker_GetAuth {


        RequestSpecification r;
        Response response;
        ValidatableResponse vr;

    @Test
     public  void getAuth()
        {

            r = RestAssured.given();
            // create the payload
            String payload = "{\n" +
                    "    \"username\" : \"admin\",\n" +
                    "    \"password\" : \"password123\"\n" +
                    "}";
            r.baseUri("https://restful-booker.herokuapp.com");
            r.basePath("/auth");
            //set header
            r.contentType(ContentType.JSON);
            r.body(payload).log().all();
            //

            //Get Response
            response = r.when().log().all().post();

            //Validate response
            vr = response.then().log().all();
            vr.statusCode(200);

            String auth = vr.extract().path("token");
            System.out.println("authentication code is " +auth);
            Assert.assertNotNull(auth);
            //Assert.assertEquals(200, 200);
            assertThat(auth).isNotNull().isNotEmpty().isNotBlank();


        }





    }

