package com.dataflow.qa.base;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

import static io.restassured.RestAssured.given;

public class BaseApiTest {
    protected static RequestSpecification req;

    @BeforeAll
    public static void setup() {
        // Permite override por -DBASE_URI/-DBASE_PATH si quieres apuntar a otro host
        RestAssured.baseURI  = System.getProperty("BASE_URI", "https://reqres.in");
        RestAssured.basePath = System.getProperty("BASE_PATH", "/api");
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();

        // Toma la API key de -DREQRES_API_KEY o variable de entorno; default = free key pública
        String apiKey = System.getProperty(
                "REQRES_API_KEY",
                System.getenv().getOrDefault("REQRES_API_KEY", "reqres-free-v1")
        );

        req = given()
                .header("x-api-key", apiKey)
                .accept("application/json")
                .contentType("application/json")
                .relaxedHTTPSValidation();
    }
}
