package com.upeu.registrocivil.model;

/**
 * Registro (acta) de nacimiento.
 * COMPOSICIÓN: un acta está formada por un recién nacido, un padre y una madre.
 */
public class ActaNacimiento {

    private int id;
    private RecienNacido recienNacido;
    private Padre padre;
    private Madre madre;

    public ActaNacimiento(RecienNacido recienNacido, Padre padre, Madre madre) {
        this.recienNacido = recienNacido;
        this.padre = padre;
        this.madre = madre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public RecienNacido getRecienNacido() {
        return recienNacido;
    }

    public Padre getPadre() {
        return padre;
    }

    public Madre getMadre() {
        return madre;
    }
}
