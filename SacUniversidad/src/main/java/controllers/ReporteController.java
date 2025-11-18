package controllers;

import models.Curso;
import models.Estudiante;
import models.Calificacion;

import java.util.*;
import java.util.stream.Collectors;

public class ReporteController {
    private final EstudianteController estudianteController;
    private final CursoController cursoController;
    private final InscripcionController inscripcionController;
    private final CalificacionController calificacionController;

    public ReporteController(EstudianteController e, CursoController c, InscripcionController i, CalificacionController ca) {
        this.estudianteController = e;
        this.cursoController = c;
        this.inscripcionController = i;
        this.calificacionController = ca;
    }

    public ArrayList<Estudiante> rankingEstudiantes(String carrera, int topN) {
        return estudianteController.rankingPorCarrera(carrera, topN);
    }

    public LinkedHashMap<String, Double> rendimientoPorCurso() {
        LinkedHashMap<String, Double> mapa = new LinkedHashMap<>();
        for (Curso cu : cursoController.listarTodos()) {
            var califs = calificacionController.listarTodas().stream()
                    .filter(c -> c.getCodigoCurso().equalsIgnoreCase(cu.getCodigo())).collect(Collectors.toList());
            double prom = califs.isEmpty() ? 0.0 : califs.stream().mapToDouble(Calificacion::getPromedioFinal).average().orElse(0.0);
            mapa.put(cu.getCodigo() + " - " + cu.getNombre(), prom);
        }
        return mapa;
    }
}
