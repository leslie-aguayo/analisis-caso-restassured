package com.dataflow.qa.get;

import com.dataflow.qa.base.BaseApiTest;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class GetUserTest extends BaseApiTest {

    @Test
    void obtenerUsuario_existente_200_y_valida_schema_y_campos() {
        given()
            .spec(req)
            .pathParam("id", 2)
        .when()
            .get("/users/{id}")
        .then()
            .statusCode(200)
            .header("Content-Type", startsWith("application/json"))
            .body(matchesJsonSchemaInClasspath("schemas/single_user.json"))
            .body("data.id", equalTo(2))
            .body("data.email", containsString("@reqres.in"))
            .time(lessThan(2000L));
    }

    @Test
    void obtenerUsuario_inexistente_404() {
        given()
            .spec(req)
            .pathParam("id", 23)
        .when()
            .get("/users/{id}")
        .then()
            .statusCode(404)
            .time(lessThan(2000L));
    }
}
