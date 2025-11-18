package controllers;

import models.Estudiante;
import utils.Validador;
import utils.FechaUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Collectors;

public class EstudianteController {
    private final ArrayList<Estudiante> lista = new ArrayList<>();

    public boolean crear(String codigo, String nombres, String apellidos, String email,
                         String fechaNacimientoISO, String carrera, double promedioAcumulado, int semestre) {
        if (!Validador.validarCodigoEstudiante(codigo)) return false;
        if (!Validador.validarNombre(nombres) || !Validador.validarNombre(apellidos)) return false;
        if (!Validador.validarEmailUniversitario(email)) return false;

        LocalDate fn = FechaUtil.parseISO(fechaNacimientoISO);
        if (!Validador.validarFechaNacimiento(fn)) return false;
        if (!Validador.validarRangoPromedio(promedioAcumulado)) return false;

        if (buscarPorCodigo(codigo).isPresent()) return false;

        lista.add(new Estudiante(codigo, nombres.trim(), apellidos.trim(), email.trim(), fn, carrera.trim(), promedioAcumulado, semestre));
        return true;
    }

    public Optional<Estudiante> buscarPorCodigo(String codigo) {
        return lista.stream().filter(e -> e.getCodigo().equalsIgnoreCase(codigo)).findFirst();
    }

    public ArrayList<Estudiante> buscarPorCarrera(String carrera) {
        return lista.stream().filter(e -> e.getCarrera().equalsIgnoreCase(carrera))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public boolean actualizar(String codigo, String email, String carrera, double promedio, int semestre) {
        Optional<Estudiante> opt = buscarPorCodigo(codigo);
        if (opt.isEmpty()) return false;
        Estudiante e = opt.get();
        if (email != null && Validador.validarEmailUniversitario(email)) e.setEmail(email);
        if (carrera != null && !carrera.isBlank()) e.setCarrera(carrera);
        if (Validador.validarRangoPromedio(promedio)) e.setPromedioAcumulado(promedio);
        if (semestre >= 1 && semestre <= 12) e.setSemestreActual(semestre);
        return true;
    }

    public boolean eliminar(String codigo) {
        return lista.removeIf(e -> e.getCodigo().equalsIgnoreCase(codigo));
    }

    public ArrayList<Estudiante> listarTodos() { return new ArrayList<>(lista); }

    public ArrayList<Estudiante> rankingPorCarrera(String carrera, int topN) {
        return lista.stream()
                .filter(e -> e.getCarrera().equalsIgnoreCase(carrera))
                .sorted(Comparator.comparingDouble(Estudiante::getPromedioAcumulado).reversed())
                .limit(topN)
                .collect(Collectors.toCollection(ArrayList::new));
    }
}
