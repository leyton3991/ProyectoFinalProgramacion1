package utils;

import java.time.LocalDate;
import java.time.Period;
import java.util.regex.Pattern;

public class Validador {
    private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern CODIGO_ESTUDIANTE = Pattern.compile("^EST\\d{6}$");
    private static final Pattern CODIGO_PROFESOR = Pattern.compile("^PRO\\d{3}$");
    private static final Pattern CODIGO_CURSO = Pattern.compile("^[A-Z]{3,8}\\d{2}$|^[A-Z]{3,8}\\d{2,3}$");

    public static boolean validarEmail(String email) {
        return email != null && EMAIL.matcher(email).matches();
    }

    public static boolean validarEmailUniversitario(String email) {
        return validarEmail(email) && email.endsWith("@universidad.edu.co");
    }

    public static boolean validarCodigoEstudiante(String codigo) {
        return codigo != null && CODIGO_ESTUDIANTE.matcher(codigo).matches();
    }

    public static boolean validarCodigoProfesor(String codigo) {
        return codigo != null && CODIGO_PROFESOR.matcher(codigo).matches();
    }

    public static boolean validarCodigoCurso(String codigo) {
        return codigo != null && CODIGO_CURSO.matcher(codigo).matches();
    }

    public static boolean validarNombre(String s) {
        return s != null && s.trim().length() >= 2;
    }

    public static boolean validarFechaNacimiento(LocalDate fecha) {
        if (fecha == null) return false;
        LocalDate hoy = LocalDate.now();
        if (fecha.isAfter(hoy)) return false;
        int edad = Period.between(fecha, hoy).getYears();
        return edad >= 16 && edad <= 80;
    }

    public static boolean validarRangoPromedio(double p) {
        return p >= 0.0 && p <= 10.0;
    }

    public static boolean validarCreditos(int c) {
        return c >= 1 && c <= 5;
    }

    public static boolean validarCupo(int cupo) {
        return cupo >= 1 && cupo <= 80;
    }
}