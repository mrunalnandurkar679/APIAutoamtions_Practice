package com.mrunal.Sample.Ex_01;

import io.qameta.allure.testng.TestInstanceParameter;
import io.restassured.listener.ResponseValidationFailureListener;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

import org.testng.annotations.Test;

public class Non_BDDStyle_Automation {

    RequestSpecification r;
    Response response;
    ValidatableResponse vr;

    @Test
    public  void test_GET_NonBDD()
    {

    }

}
