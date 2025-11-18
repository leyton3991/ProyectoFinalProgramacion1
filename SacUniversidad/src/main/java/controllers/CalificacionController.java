package controllers;

import models.Calificacion;

import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

public class CalificacionController {
    private final InscripcionController inscripcionController;
    private final ArrayList<Calificacion> lista = new ArrayList<>();

    public CalificacionController(InscripcionController iCtrl) {
        this.inscripcionController = iCtrl;
    }

    public boolean registrarCalificacion(String codEstudiante, String codCurso, double n1, double n2, double nf) {
        // Registrar calificacion solo si existe inscripcion
        boolean existe = inscripcionController.listarTodas().stream()
                .anyMatch(i -> i.getCodigoEstudiante().equalsIgnoreCase(codEstudiante)
                        && i.getCodigoCurso().equalsIgnoreCase(codCurso));
        if (!existe) return false;
        Calificacion c = new Calificacion(codEstudiante, codCurso, n1, n2, nf);
        lista.add(c);
        inscripcionController.marcarCompletada(codEstudiante, codCurso);
        return true;
    }

    public Optional<Calificacion> buscar(String codEstudiante, String codCurso) {
        return lista.stream().filter(c -> c.getCodigoEstudiante().equalsIgnoreCase(codEstudiante)
                && c.getCodigoCurso().equalsIgnoreCase(codCurso)).findFirst();
    }

    public ArrayList<Calificacion> listarTodas() { return new ArrayList<>(lista); }

    public double promedioDeEstudiante(String codEstudiante) {
        var califs = lista.stream().filter(c -> c.getCodigoEstudiante().equalsIgnoreCase(codEstudiante))
                .collect(Collectors.toList());
        if (califs.isEmpty()) return 0.0;
        return califs.stream().mapToDouble(Calificacion::getPromedioFinal).average().orElse(0.0);
    }
}
