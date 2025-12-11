package edu.praktikum.sprint7;

import edu.praktikum.sprint7.client.ApiClient;
import edu.praktikum.sprint7.model.Courier;
import edu.praktikum.sprint7.model.CourierLoginResponse;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static edu.praktikum.sprint7.generator.CourierGenerator.randomCourier;
import static edu.praktikum.sprint7.model.CourierCreds.credsFrom;
import static org.apache.http.HttpStatus.SC_CREATED;
import static org.apache.http.HttpStatus.SC_OK;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CourierTests {

    private ApiClient apiClient = new ApiClient();
    private String id;

    @Test
    public void createCourier() {
        Courier courier = randomCourier();
        Response response = apiClient.createCourier(courier);

        assertEquals(SC_CREATED, response.statusCode(), "Статус-код некорректен");

        Response loginResponse = apiClient.loginCourier(credsFrom(courier));
        id = loginResponse.as(CourierLoginResponse.class).getId();

        assertEquals(SC_OK, loginResponse.statusCode(), "Статус-код некорректен");
    }

    @AfterEach
    public void tearDown() {
        apiClient.deleteCourier(id);
    }
}
