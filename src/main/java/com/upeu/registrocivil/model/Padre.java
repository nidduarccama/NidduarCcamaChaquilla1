package com.upeu.registrocivil.model;

/** HERENCIA: el padre es una Persona. */
public class Padre extends Persona {

    public Padre(String nombre) {
        super(nombre);
    }

    @Override
    public String getRol() {
        return "Padre";
    }
}
