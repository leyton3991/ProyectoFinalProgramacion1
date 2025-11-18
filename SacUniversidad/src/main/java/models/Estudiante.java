package models;

import java.time.LocalDate;

public class Estudiante {
    private String codigo;
    private String nombres;
    private String apellidos;
    private String email;
    private LocalDate fechaNacimiento;
    private String carrera;
    private double promedioAcumulado;
    private int semestreActual;

    public Estudiante(String codigo, String nombres, String apellidos, String email,
                      LocalDate fechaNacimiento, String carrera, double promedioAcumulado, int semestreActual) {
        this.codigo = codigo;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
        this.carrera = carrera;
        this.promedioAcumulado = promedioAcumulado;
        this.semestreActual = semestreActual;
    }

    public String getCodigo() { return codigo; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getEmail() { return email; }
    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public String getCarrera() { return carrera; }
    public double getPromedioAcumulado() { return promedioAcumulado; }
    public int getSemestreActual() { return semestreActual; }

    public void setNombres(String nombres) { this.nombres = nombres; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public void setEmail(String email) { this.email = email; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public void setCarrera(String carrera) { this.carrera = carrera; }
    public void setPromedioAcumulado(double promedioAcumulado) { this.promedioAcumulado = promedioAcumulado; }
    public void setSemestreActual(int semestreActual) { this.semestreActual = semestreActual; }

    @Override
    public String toString() {
        return codigo + " - " + nombres + " " + apellidos + " (" + carrera + "), Prom: " + promedioAcumulado;
    }
}