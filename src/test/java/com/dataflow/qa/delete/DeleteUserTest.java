package com.dataflow.qa.delete;

import com.dataflow.qa.base.BaseApiTest;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class DeleteUserTest extends BaseApiTest {

    @Test
    void eliminarUsuario_204_sin_cuerpo() {
        given()
            .spec(req)
            .pathParam("id", 2)
        .when()
            .delete("/users/{id}")
        .then()
            .statusCode(204)
            .time(lessThan(2000L));
    }
}
