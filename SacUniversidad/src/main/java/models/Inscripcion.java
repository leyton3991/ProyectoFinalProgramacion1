package models;

import java.time.LocalDate;

public class Inscripcion {
    private String codigoEstudiante;
    private String codigoCurso;
    private LocalDate fechaInscripcion;
    private String estado; // Activa, Retirada, Completada

    public Inscripcion(String codigoEstudiante, String codigoCurso, LocalDate fechaInscripcion, String estado) {
        this.codigoEstudiante = codigoEstudiante;
        this.codigoCurso = codigoCurso;
        this.fechaInscripcion = fechaInscripcion;
        this.estado = estado;
    }

    public String getCodigoEstudiante() { return codigoEstudiante; }
    public String getCodigoCurso() { return codigoCurso; }
    public LocalDate getFechaInscripcion() { return fechaInscripcion; }
    public String getEstado() { return estado; }

    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return codigoEstudiante + " -> " + codigoCurso + " (" + estado + ", " + fechaInscripcion + ")";
    }
}
