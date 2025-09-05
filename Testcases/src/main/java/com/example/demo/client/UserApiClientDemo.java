package com.example.demo.client;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class UserApiClientDemo {
    public static void main(String[] args) {
        RestAssured.baseURI = "http://localhost:8080";
        Response createResp = RestAssured.given()
                .contentType(ContentType.JSON)
                .body("{\"name\":\"Mohan\",\"email\":\"mohan@example.com\"}")
                .post("/users");
        System.out.println("Create Response: " + createResp.getBody().asString());
        int id = createResp.jsonPath().getInt("id");
        Response getResp = RestAssured.get("/users/" + id);
        System.out.println("Get Response: " + getResp.getBody().asString());
        Response updateResp = RestAssured.given()
                .contentType(ContentType.JSON)
                .body("{\"name\":\"Mohan Updated\",\"email\":\"mohan.updated@example.com\"}")
                .put("/users/" + id);
        System.out.println("Update Response: " + updateResp.getBody().asString());
        Response deleteResp = RestAssured.delete("/users/" + id);
        System.out.println("Delete Status: " + deleteResp.statusCode());
    }
}