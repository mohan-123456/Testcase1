package com.example.demo;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
public class UserApiTest {
    @BeforeEach
    void setup() {
        RestAssured.baseURI = "http://localhost:8080";
    }
    @Test
    void testCreateGetUpdateDeleteUser() {
        int userId =
            given()
                .contentType(ContentType.JSON)
                .body("{\"name\":\"Mohan\",\"email\":\"mohan@example.com\"}")
            .when()
                .post("/users")
            .then()
                .statusCode(200)
                .body("id", notNullValue())
                .body("name", equalTo("Mohan"))
                .extract()
                .path("id");
        given().when().get("/users/" + userId)
                .then().statusCode(200).body("name", equalTo("Mohan"));
        given()
            .contentType(ContentType.JSON)
            .body("{\"name\":\"Mohan Updated\",\"email\":\"mohan.updated@example.com\"}")
        .when()
            .put("/users/" + userId)
        .then()
            .statusCode(200)
            .body("name", equalTo("Mohan Updated"));
        given().when().delete("/users/" + userId)
                .then().statusCode(204);
    }
}