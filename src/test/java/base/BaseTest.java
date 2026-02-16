package base;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class BaseTest {

    protected RequestSpecification request;

    public void setup() {
        RestAssured.baseURI = "https://api.restful-api.dev";
        request = RestAssured.given()
                .header("Content-Type", "application/json")
                .log().all();
    }
}