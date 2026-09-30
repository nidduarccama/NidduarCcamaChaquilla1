package com.upeu.registrocivil.controller;

import com.upeu.registrocivil.model.ActaNacimiento;
import com.upeu.registrocivil.model.Madre;
import com.upeu.registrocivil.model.Padre;
import com.upeu.registrocivil.model.RecienNacido;
import com.upeu.registrocivil.repository.ActaRepositorio;
import com.upeu.registrocivil.repository.Repositorio;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/** Lógica de negocio y validaciones. La vista solo se comunica con esta clase. */
public class ActaController {

    private final Repositorio<ActaNacimiento> repositorio = new ActaRepositorio();

    public ActaController() {
        // Datos de ejemplo
        crear("Lucía Mamani Quispe", LocalDate.of(2026, 3, 14), "Hospital Carlos Monge Medrano",
                "Juan Mamani Cutipa", "Rosa Quispe Huanca");
        crear("Mateo Flores Condori", LocalDate.of(2026, 5, 2), "Clínica Puno",
                "Luis Flores Apaza", "Ana Condori Ticona");
    }

    // ---------- CREATE ----------
    public ActaNacimiento crear(String nombre, LocalDate fecha, String lugar,
                                String padre, String madre) {
        validar(nombre, fecha, lugar, padre, madre);
        ActaNacimiento acta = construir(nombre, fecha, lugar, padre, madre);
        repositorio.crear(acta);
        return acta;
    }

    // ---------- READ ----------
    public List<ActaNacimiento> listar() {
        return repositorio.listar();
    }

    public List<ActaNacimiento> buscar(String texto) {
        String t = texto == null ? "" : texto.trim().toLowerCase();
        if (t.isEmpty()) {
            return listar();
        }
        return repositorio.listar().stream()
                .filter(a -> a.getRecienNacido().getNombre().toLowerCase().contains(t)
                        || a.getPadre().getNombre().toLowerCase().contains(t)
                        || a.getMadre().getNombre().toLowerCase().contains(t)
                        || a.getRecienNacido().getLugarNacimiento().toLowerCase().contains(t))
                .collect(Collectors.toList());
    }

    // ---------- UPDATE ----------
    public void modificar(int id, String nombre, LocalDate fecha, String lugar,
                          String padre, String madre) {
        validar(nombre, fecha, lugar, padre, madre);
        ActaNacimiento acta = construir(nombre, fecha, lugar, padre, madre);
        acta.setId(id);
        if (!repositorio.actualizar(acta)) {
            throw new IllegalArgumentException("No se encontró el registro a modificar.");
        }
    }

    // ---------- DELETE ----------
    public void eliminar(int id) {
        if (!repositorio.eliminar(id)) {
            throw new IllegalArgumentException("No se encontró el registro a eliminar.");
        }
    }

    // ---------- Auxiliares ----------
    private ActaNacimiento construir(String nombre, LocalDate fecha, String lugar,
                                     String padre, String madre) {
        return new ActaNacimiento(
                new RecienNacido(nombre.trim(), fecha, lugar.trim()),
                new Padre(padre.trim()),
                new Madre(madre.trim()));
    }

    private void validar(String nombre, LocalDate fecha, String lugar, String padre, String madre) {
        if (vacio(nombre) || vacio(lugar) || vacio(padre) || vacio(madre) || fecha == null) {
            throw new IllegalArgumentException("Complete todos los campos.");
        }
        if (fecha.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser futura.");
        }
    }

    private boolean vacio(String s) {
        return s == null || s.trim().isEmpty();
    }
}
