package com.upeu.registrocivil.model;

/**
 * Clase abstracta base (ABSTRACCIÓN + ENCAPSULAMIENTO).
 * Toda persona del acta tiene un nombre y un rol.
 */
public abstract class Persona {

    private String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** Método abstracto: cada subclase define su rol (POLIMORFISMO). */
    public abstract String getRol();

    @Override
    public String toString() {
        return getRol() + ": " + nombre;
    }
}
