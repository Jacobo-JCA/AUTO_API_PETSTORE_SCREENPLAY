package com.miejemplo.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class UserResponseName implements Question<String> {
    public static UserResponseName value() {
        return new UserResponseName();
    }

    @Override
    public String answeredBy(Actor actor) {
        return SerenityRest.lastResponse().path("firstName");
    }
}
