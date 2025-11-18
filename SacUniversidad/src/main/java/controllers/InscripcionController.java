package controllers;

import models.Curso;
import models.Estudiante;
import models.Inscripcion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

public class InscripcionController {
    private final EstudianteController estudianteController;
    private final CursoController cursoController;
    private final ArrayList<Inscripcion> lista = new ArrayList<>();

    public InscripcionController(EstudianteController eCtrl, CursoController cCtrl) {
        this.estudianteController = eCtrl;
        this.cursoController = cCtrl;
    }

    public String procesarInscripcion(String codEstudiante, String codCurso) {
        Optional<Estudiante> e = estudianteController.buscarPorCodigo(codEstudiante);
        Optional<Curso> c = cursoController.buscarPorCodigo(codCurso);
        if (e.isEmpty() || c.isEmpty()) return "El Estudiante o curso no existe";
        Curso curso = c.get();

        // Validar prerrequisitos (simple: que haya estado inscrito en los pre)
        for (String pre : curso.getPrerrequisitos()) {
            boolean aprobado = lista.stream().anyMatch(i -> i.getCodigoEstudiante().equalsIgnoreCase(codEstudiante)
                    && i.getCodigoCurso().equalsIgnoreCase(pre)
                    && ("Completada".equalsIgnoreCase(i.getEstado()) || "Activa".equalsIgnoreCase(i.getEstado())));
            if (!aprobado) return "No cumple prerrequisitos: " + pre;
        }

        if (!curso.tieneCupoDisponible()) return "Sin cupo";

        // Registrar
        curso.inscribir(codEstudiante);
        Inscripcion ins = new Inscripcion(codEstudiante, codCurso, LocalDate.now(), "Activa");
        lista.add(ins);
        return "Inscripción exitosa";
    }

    public boolean marcarCompletada(String codEstudiante, String codCurso) {
        Optional<Inscripcion> opt = lista.stream()
                .filter(i -> i.getCodigoEstudiante().equalsIgnoreCase(codEstudiante)
                        && i.getCodigoCurso().equalsIgnoreCase(codCurso)).findFirst();
        if (opt.isEmpty()) return false;
        opt.get().setEstado("Completada");
        return true;
    }

    public ArrayList<Inscripcion> listarTodas() { return new ArrayList<>(lista); }

    public ArrayList<Inscripcion> buscarPorRangoFechas(LocalDate inicio, LocalDate fin) {
        return lista.stream().filter(i -> (i.getFechaInscripcion().isEqual(inicio) || i.getFechaInscripcion().isAfter(inicio))
                        && (i.getFechaInscripcion().isEqual(fin) || i.getFechaInscripcion().isBefore(fin)))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<Inscripcion> buscarPorCarrera(String carrera) {
        return lista.stream().filter(i -> estudianteController.buscarPorCodigo(i.getCodigoEstudiante())
                        .map(e -> e.getCarrera().equalsIgnoreCase(carrera)).orElse(false))
                .collect(Collectors.toCollection(ArrayList::new));
    }
}