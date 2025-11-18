package models;

public class Calificacion {
    private String codigoEstudiante;
    private String codigoCurso;
    private double nota1;
    private double nota2;
    private double notaFinal;
    private double promedioFinal;
    private String estado; // Aprobado, Reprobado, Pendiente

    public Calificacion(String codigoEstudiante, String codigoCurso, double nota1, double nota2, double notaFinal) {
        this.codigoEstudiante = codigoEstudiante;
        this.codigoCurso = codigoCurso;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.notaFinal = notaFinal;
        calcularPromedioFinal();
    }

    public String getCodigoEstudiante() { return codigoEstudiante; }
    public String getCodigoCurso() { return codigoCurso; }
    public double getPromedioFinal() { return promedioFinal; }
    public String getEstado() { return estado; }

    public void calcularPromedioFinal() {
        // 30% + 30% + 40%
        this.promedioFinal = (nota1 * 0.3) + (nota2 * 0.3) + (notaFinal * 0.4);
        this.estado = (promedioFinal >= 3.0) ? "Aprueba" : "Perdio";
    }

    @Override
    public String toString() {
        return codigoEstudiante + "@" + codigoCurso + " = " + String.format("%.2f", promedioFinal) + " (" + estado + ")";
    }
}
