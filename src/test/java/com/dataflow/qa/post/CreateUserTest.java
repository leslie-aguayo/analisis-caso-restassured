package com.dataflow.qa.post;

import com.dataflow.qa.base.BaseApiTest;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class CreateUserTest extends BaseApiTest {

    @Test
    void crearUsuario_201_y_valida_schema_y_campos() {
        String payload = "{ \"name\": \"morpheus\", \"job\": \"leader\" }";

        given()
            .spec(req)
            .body(payload)
        .when()
            .post("/users")
        .then()
            .statusCode(201)
            .header("Content-Type", startsWith("application/json"))
            .body(matchesJsonSchemaInClasspath("schemas/create_user.json"))
            .body("name", equalTo("morpheus"))
            .body("job", equalTo("leader"))
            .body("id", not(isEmptyOrNullString()))
            .body("createdAt", not(isEmptyOrNullString()))
            .time(lessThan(2000L));
    }

    @Test
    void registrarUsuario_faltaPassword_400() {
        String payload = "{ \"email\": \"sydney@fife\" }";

        given()
            .spec(req)
            .body(payload)
        .when()
            .post("/register")
        .then()
            .statusCode(400)
            .header("Content-Type", startsWith("application/json"))
            .body("error", anyOf(equalTo("Missing password"), notNullValue()))
            .time(lessThan(2000L));
    }
}
