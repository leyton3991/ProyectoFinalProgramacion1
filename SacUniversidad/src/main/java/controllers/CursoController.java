package controllers;

import models.Curso;
import models.Profesor;
import utils.Validador;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

public class CursoController {
    private final ArrayList<Curso> lista = new ArrayList<>();

    public boolean crear(String codigo, String nombre, int creditos, int cupoMaximo,
                         String codigoProfesor, String horario, String salon) {
        if (!Validador.validarCodigoCurso(codigo)) return false;
        if (!Validador.validarNombre(nombre) || !Validador.validarCreditos(creditos) || !Validador.validarCupo(cupoMaximo))
            return false;
        if (buscarPorCodigo(codigo).isPresent()) return false;
        lista.add(new Curso(codigo, nombre.trim(), creditos, cupoMaximo, codigoProfesor.trim(), horario.trim(), salon.trim()));
        return true;
    }

    public Optional<Curso> buscarPorCodigo(String codigo) {
        return lista.stream().filter(c -> c.getCodigo().equalsIgnoreCase(codigo)).findFirst();
    }

    public void agregarPrerrequisito(String curso, String prerrequisito) {
        buscarPorCodigo(curso).ifPresent(c -> c.agregarPrerrequisito(prerrequisito));
    }

    public ArrayList<Curso> listarTodos() { return new ArrayList<>(lista); }

    public ArrayList<Curso> cursosConCuposBajos(int limite) {
        return lista.stream().filter(c -> (c.getCupoMaximo() - c.getInscritos().size()) <= limite)
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
