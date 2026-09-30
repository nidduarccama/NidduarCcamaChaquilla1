package com.upeu.registrocivil.repository;

import java.util.List;
import java.util.Optional;

/** Interfaz genérica CRUD (INTERFAZ + GENERICS). */
public interface Repositorio<T> {

    void crear(T elemento);

    List<T> listar();

    Optional<T> buscarPorId(int id);

    boolean actualizar(T elemento);

    boolean eliminar(int id);
}
