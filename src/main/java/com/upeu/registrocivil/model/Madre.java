package com.upeu.registrocivil.model;

/** HERENCIA: la madre es una Persona. */
public class Madre extends Persona {

    public Madre(String nombre) {
        super(nombre);
    }

    @Override
    public String getRol() {
        return "Madre";
    }
}
