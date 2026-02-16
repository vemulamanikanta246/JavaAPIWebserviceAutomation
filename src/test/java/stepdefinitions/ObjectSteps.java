package stepdefinitions;

import base.BaseTest;
import context.TestContext;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.junit.Assert;

import java.util.HashMap;
import java.util.Map;

public class ObjectSteps extends BaseTest {

    public ObjectSteps() {
        setup();
    }

    @Given("an object is created with name {string}, cpu {string}, price {double}")
    public void createObject(String name, String cpu, double price) {

        Map<String, Object> data = new HashMap<>();
        data.put("CPU model", cpu);
        data.put("price", price);

        Map<String, Object> body = new HashMap<>();
        body.put("name", name);
        body.put("data", data);

        Response response = request.body(body).post("/objects");

        TestContext.setResponse(response);
        TestContext.setObjectId(response.jsonPath().getString("id"));
    }

    @When("the created object is retrieved")
    public void retrieveObject() {
        Response response = request.get("/objects/" + TestContext.getObjectId());
        TestContext.setResponse(response);
    }

    @When("all objects are requested")
    public void listObjects() {
        Response response = request.get("/objects");
        TestContext.setResponse(response);
    }

    @When("an invalid object id is requested")
    public void invalidObject() {
        Response response = request.get("/objects/invalid-id-12345");
        TestContext.setResponse(response);
    }

    @Then("the response status should be {int}")
    public void validateStatus(int statusCode) {
        Assert.assertEquals(statusCode, TestContext.getResponse().getStatusCode());
    }

    @Then("the object name should be {string}")
    public void validateName(String expectedName) {
        String actualName = TestContext.getResponse().jsonPath().getString("name");
        Assert.assertEquals(expectedName, actualName);
    }

    @Then("the response list should not be empty")
    public void validateListNotEmpty() {
        Assert.assertTrue(TestContext.getResponse().jsonPath().getList("$").size() > 0);
    }
}