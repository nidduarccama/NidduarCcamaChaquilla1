package com.upeu.registrocivil.repository;

import com.upeu.registrocivil.model.ActaNacimiento;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** "Base de datos" en memoria usando ArrayList. */
public class ActaRepositorio implements Repositorio<ActaNacimiento> {

    private final ArrayList<ActaNacimiento> actas = new ArrayList<>();
    private int siguienteId = 1;

    @Override
    public void crear(ActaNacimiento acta) {
        acta.setId(siguienteId++);
        actas.add(acta);
    }

    @Override
    public List<ActaNacimiento> listar() {
        return new ArrayList<>(actas); // copia defensiva
    }

    @Override
    public Optional<ActaNacimiento> buscarPorId(int id) {
        for (ActaNacimiento a : actas) {
            if (a.getId() == id) {
                return Optional.of(a);
            }
        }
        return Optional.empty();
    }

    @Override
    public boolean actualizar(ActaNacimiento nueva) {
        for (int i = 0; i < actas.size(); i++) {
            if (actas.get(i).getId() == nueva.getId()) {
                actas.set(i, nueva);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(int id) {
        return actas.removeIf(a -> a.getId() == id);
    }
}
