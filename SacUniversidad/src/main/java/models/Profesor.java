package models;

import java.util.ArrayList;

public class Profesor {
    private String codigo;
    private String nombres;
    private String apellidos;
    private String especialidad;
    private String email;
    private ArrayList<String> cursosAsignados = new ArrayList<>();

    public Profesor(String codigo, String nombres, String apellidos, String especialidad, String email) {
        this.codigo = codigo;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.especialidad = especialidad;
        this.email = email;
    }

    public String getCodigo() { return codigo; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
    public String getEspecialidad() { return especialidad; }
    public String getEmail() { return email; }
    public ArrayList<String> getCursosAsignados() { return cursosAsignados; }

    public void asignarCurso(String codigoCurso) {
        if (!cursosAsignados.contains(codigoCurso)) cursosAsignados.add(codigoCurso);
    }
    public void desasignarCurso(String codigoCurso) {
        cursosAsignados.remove(codigoCurso);
    }
    public int obtenerCargaAcademica() {
        return cursosAsignados.size();
    }

    @Override
    public String toString() {
        return codigo + " - " + nombres + " " + apellidos + " (" + especialidad + ")";
    }
}
