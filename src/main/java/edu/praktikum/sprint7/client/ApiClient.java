package edu.praktikum.sprint7.client;

import edu.praktikum.sprint7.model.Courier;
import edu.praktikum.sprint7.model.CourierCreds;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

public class ApiClient {

    private static final String API_V1_COURIER = "/api/v1/courier";
    private static final String API_V1_COURIER_LOGIN = "/api/v1/courier/login";

    public ApiClient() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru/";
    }

    public Response createCourier(Courier courier) {
        return given()
                .contentType(JSON)
                .body(courier)
                .when()
                .post(API_V1_COURIER);
    }

    public Response loginCourier(CourierCreds creds) {
        return given()
                .contentType(JSON)
                .body(creds)
                .when()
                .post(API_V1_COURIER_LOGIN);
    }

    public Response deleteCourier(String id) {
        return given()
                .header("Content-type", "application/json")
                .when()
                .delete(API_V1_COURIER + "/" + id);
    }
}
