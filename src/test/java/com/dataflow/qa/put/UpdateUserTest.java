package com.dataflow.qa.put;

import com.dataflow.qa.base.BaseApiTest;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UpdateUserTest extends BaseApiTest {

    @Test
    void actualizarUsuario_put_200_y_valida_campos() {
        String payload = "{ \"name\": \"morpheus\", \"job\": \"zion resident\" }";

        given()
            .spec(req)
            .pathParam("id", 2)
            .body(payload)
        .when()
            .put("/users/{id}")
        .then()
            .statusCode(200)
            .header("Content-Type", startsWith("application/json"))
            .body("name", equalTo("morpheus"))
            .body("job", equalTo("zion resident"))
            .body("updatedAt", not(isEmptyOrNullString()))
            .time(lessThan(2000L));
    }
}
