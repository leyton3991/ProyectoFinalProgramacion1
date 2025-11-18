package models;

import java.util.ArrayList;

public class Curso {
    private String codigo;
    private String nombre;
    private int creditos;
    private int cupoMaximo;
    private String codigoProfesor;
    private ArrayList<String> prerrequisitos = new ArrayList<>();
    private String horario;
    private String salon;
    private ArrayList<String> inscritos = new ArrayList<>();

    public Curso(String codigo, String nombre, int creditos, int cupoMaximo,
                 String codigoProfesor, String horario, String salon) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.cupoMaximo = cupoMaximo;
        this.codigoProfesor = codigoProfesor;
        this.horario = horario;
        this.salon = salon;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public int getCreditos() { return creditos; }
    public int getCupoMaximo() { return cupoMaximo; }
    public String getCodigoProfesor() { return codigoProfesor; }
    public ArrayList<String> getPrerrequisitos() { return prerrequisitos; }
    public String getHorario() { return horario; }
    public String getSalon() { return salon; }
    public ArrayList<String> getInscritos() { return inscritos; }

    public void agregarPrerrequisito(String codigoCurso) { if (!prerrequisitos.contains(codigoCurso)) prerrequisitos.add(codigoCurso); }
    public boolean tieneCupoDisponible() { return inscritos.size() < cupoMaximo; }
    public void inscribir(String codEstudiante) { if (!inscritos.contains(codEstudiante)) inscritos.add(codEstudiante); }
    public void retirar(String codEstudiante) { inscritos.remove(codEstudiante); }

    @Override
    public String toString() { return codigo + " - " + nombre + " (" + creditos + " créditos, cupo " + cupoMaximo + ")"; }
}
