package AutomationTest.vedlogic.stepdefinitions;

import AutomationTest.vedlogic.api.ReqResClient;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

public class APISteps {
    private final ReqResClient reqResClient = new ReqResClient();
    private Response response;

    @Given("the ReqRes API client is available")
    public void theReqResApiClientIsAvailable() {
        Assert.assertNotNull(reqResClient);
    }

    @When("the user fetches user with id {int}")
    public void theUserFetchesUserWithId(Integer userId) {
        response = reqResClient.getUser(userId);
    }

    @When("the user creates a new ReqRes user with name {string} and job {string}")
    public void theUserCreatesANewReqResUserWithNameAndJob(String name, String job) {
        response = reqResClient.createUser(name, job);
    }

    @Then("the API response status should be {int}")
    public void theApiResponseStatusShouldBe(Integer statusCode) {
        Assert.assertNotNull(response);
        Assert.assertTrue(response.getTime() < 5000);
        System.out.println("STATUS CODE = " + response.getStatusCode());
        System.out.println("RESPONSE = ");
        response.prettyPrint();
        Assert.assertEquals(response.getStatusCode(), statusCode.intValue());
    }

    @Then("the response should contain first name {string}")
    public void theResponseShouldContainFirstName(String firstName) {
        Assert.assertEquals(response.jsonPath().getString("data.first_name"), firstName);
    }

    @Then("the created response should contain name {string}")
    public void theCreatedResponseShouldContainName(String name) {
        Assert.assertEquals(response.jsonPath().getString("name"), name);
    }

    @When("the user fetches users list page {int}")
    public void theUserFetchesUsersListPage(Integer page) {
        response = reqResClient.listUsers(page);
    }

    @Then("the response page should be {int}")
    public void theResponsePageShouldBe(Integer page) {
        Assert.assertEquals(response.jsonPath().getInt("page"), page.intValue());
    }

    @When("the user updates ReqRes user with id {int} name {string} and job {string}")
    public void theUserUpdatesReqResUser(Integer userId, String name, String job) {
        response = reqResClient.updateUser(userId, name, job);
    }

    @Then("the updated response should contain job {string}")
    public void theUpdatedResponseShouldContainJob(String job) {
        Assert.assertEquals(response.jsonPath().getString("job"), job);
    }

    @When("the user deletes ReqRes user with id {int}")
    public void theUserDeletesReqResUser(Integer userId) {
        response = reqResClient.deleteUser(userId);
    }
}
