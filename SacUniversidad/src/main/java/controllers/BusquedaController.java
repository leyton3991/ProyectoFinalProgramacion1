package controllers;

import models.Curso;
import models.Estudiante;
import models.Profesor;
import models.Inscripcion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

public class BusquedaController {
    private final EstudianteController estudianteController;
    private final ProfesorController profesorController;
    private final CursoController cursoController;
    private final InscripcionController inscripcionController;

    public BusquedaController(EstudianteController e, ProfesorController p, CursoController c, InscripcionController i) {
        this.estudianteController = e;
        this.profesorController = p;
        this.cursoController = c;
        this.inscripcionController = i;
    }

    public ArrayList<Estudiante> buscarEstudiantesNombreContiene(String patron) {
        String p = patron.toLowerCase();
        return estudianteController.listarTodos().stream()
                .filter(e -> (e.getNombres() + " " + e.getApellidos()).toLowerCase().contains(p))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Curso> cursosConCuposBajos(int limite) {
        return cursoController.cursosConCuposBajos(limite);
    }

    public ArrayList<Profesor> profesoresFrecuentes() {
        return profesorController.profesoresConMultiplesCursos();
    }

    public ArrayList<Inscripcion> inscripcionesEntre(LocalDate inicio, LocalDate fin) {
        return inscripcionController.buscarPorRangoFechas(inicio, fin);
    }

    public String nombreMasLargo() {
        return estudianteController.listarTodos().stream()
                .map(e -> e.getNombres() + " " + e.getApellidos())
                .max(Comparator.comparingInt(String::length)).orElse("N/A");
    }
}
