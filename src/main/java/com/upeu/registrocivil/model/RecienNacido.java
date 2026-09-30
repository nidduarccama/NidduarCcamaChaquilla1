package com.upeu.registrocivil.model;

import java.time.LocalDate;

/** HERENCIA: el recién nacido es una Persona con fecha y lugar de nacimiento. */
public class RecienNacido extends Persona {

    private LocalDate fechaNacimiento;
    private String lugarNacimiento; // hospital o lugar

    public RecienNacido(String nombre, LocalDate fechaNacimiento, String lugarNacimiento) {
        super(nombre);
        this.fechaNacimiento = fechaNacimiento;
        this.lugarNacimiento = lugarNacimiento;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getLugarNacimiento() {
        return lugarNacimiento;
    }

    public void setLugarNacimiento(String lugarNacimiento) {
        this.lugarNacimiento = lugarNacimiento;
    }

    @Override
    public String getRol() {
        return "Recién nacido";
    }
}
