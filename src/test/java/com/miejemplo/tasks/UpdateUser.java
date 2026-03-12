package com.miejemplo.tasks;

import com.miejemplo.models.User;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Put;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class UpdateUser implements Task {
    private final String username;
    private final User user;

    public UpdateUser(String username, User user) {
        this.username = username;
        this.user = user;
    }

    public static UpdateUser withData(String username, User user) {
        return instrumented(UpdateUser.class, username, user);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Put.to("/user/{username}")
                        .with(request -> request.pathParam("username", username)
                                .header("Content-Type", "application/json")
                                .body(user)));
    }
}
