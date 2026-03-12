package com.miejemplo.questions;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Question;

public class LastResponseStatus implements Question<Integer> {
    public static LastResponseStatus is() {
        return new LastResponseStatus();
    }

    @Override
    public Integer answeredBy(net.serenitybdd.screenplay.Actor actor) {
        return SerenityRest.lastResponse().statusCode();
    }
}
