package com.miejemplo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class GetUser implements Task {
    private final String username;

    public GetUser(String username) {
        this.username = username;
    }

    public static GetUser withName(String username) {
        return instrumented(GetUser.class, username);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Get.resource("/user/{username}").with(request -> request.pathParam("username", username)));
    }
}
