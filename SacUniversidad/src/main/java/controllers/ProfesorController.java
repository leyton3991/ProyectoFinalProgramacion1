package controllers;

import models.Profesor;
import utils.Validador;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

public class ProfesorController {
    private final ArrayList<Profesor> lista = new ArrayList<>();

    public boolean crear(String codigo, String nombres, String apellidos, String especialidad, String email) {
        if (!Validador.validarCodigoProfesor(codigo)) return false;
        if (!Validador.validarNombre(nombres) || !Validador.validarNombre(apellidos)) return false;
        if (!Validador.validarEmail(email)) return false;
        if (buscarPorCodigo(codigo).isPresent()) return false;
        lista.add(new Profesor(codigo, nombres.trim(), apellidos.trim(), especialidad.trim(), email.trim()));
        return true;
    }

    public Optional<Profesor> buscarPorCodigo(String codigo) {
        return lista.stream().filter(p -> p.getCodigo().equalsIgnoreCase(codigo)).findFirst();
    }

    public ArrayList<Profesor> listarTodos() { return new ArrayList<>(lista); }

    public ArrayList<Profesor> profesoresConMultiplesCursos() {
        return lista.stream().filter(p -> p.obtenerCargaAcademica() >= 2)
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
