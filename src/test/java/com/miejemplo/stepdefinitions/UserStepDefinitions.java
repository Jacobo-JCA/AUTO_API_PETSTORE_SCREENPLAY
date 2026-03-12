package com.miejemplo.stepdefinitions;

import com.miejemplo.models.User;
import com.miejemplo.questions.LastResponseStatus;
import com.miejemplo.questions.UserResponseName;
import com.miejemplo.tasks.*;
import io.cucumber.java.en.*;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.thucydides.model.util.EnvironmentVariables;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class UserStepDefinitions {

    private EnvironmentVariables environmentVariables;
    private User currentUser;

    @Given("que el actor desea gestionar usuarios en la API")
    public void setup() {
        String baseUrl = null;
        if (environmentVariables != null) {
            baseUrl = EnvironmentSpecificConfiguration.from(environmentVariables)
                    .getProperty("restapi.baseurl");
        }
        if (baseUrl == null || baseUrl.isEmpty()) {
            baseUrl = "https://petstore.swagger.io/v2";
        }
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("User").whoCan(CallAnApi.at(baseUrl));
    }

    @When("el intenta crear un usuario con los siguientes datos")
    public void createUser(List<Map<String, String>> data) {
        Map<String, String> row = data.get(0);
        currentUser = new User(
                Integer.parseInt(row.get("id")),
                row.get("username"),
                row.get("firstName"),
                row.get("lastName"),
                row.get("email"),
                row.get("password"),
                row.get("phone"),
                Integer.parseInt(row.get("userStatus")));
        OnStage.theActorInTheSpotlight().attemptsTo(CreateUser.withData(currentUser));
    }

    @Then("el deberia ver el codigo de estado {int}")
    public void verifyStatus(int statusCode) {
        OnStage.theActorInTheSpotlight().should(seeThat(LastResponseStatus.is(), equalTo(statusCode)));
    }

    @When("el consulta el usuario con el nombre {string}")
    public void getByUsername(String username) {
        OnStage.theActorInTheSpotlight().attemptsTo(GetUser.withName(username));
    }

    @Then("el deberia ver que el nombre es {string}")
    public void verifyName(String firstName) {
        OnStage.theActorInTheSpotlight().should(seeThat(UserResponseName.value(), equalTo(firstName)));
    }

    @When("el actualiza el nombre del usuario {string} a {string}")
    public void updateUsername(String username, String newFirstName) {
        currentUser.setFirstName(newFirstName);
        OnStage.theActorInTheSpotlight().attemptsTo(UpdateUser.withData(username, currentUser));
    }

    @When("el elimina el usuario con el nombre {string}")
    public void deleteByUsername(String username) {
        OnStage.theActorInTheSpotlight().attemptsTo(DeleteUser.withName(username));
    }
}
