package models;

import java.util.Objects;

public abstract class Asignatura {

    private String nombre;
    private String docente;
    public static final int CANTIDAD_SEMANAS_SEMESTRE = 24;

    public Asignatura(String nombre, String docente) {
        this.nombre = nombre;
        this.docente = docente;
    }

    public abstract double calcularCargaHoraria();

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocente() {
        return docente;
    }

    public void setDocente(String docente) {
        this.docente = docente;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Asignatura that = (Asignatura) o;
        return Objects.equals(nombre, that.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }

    @Override
    public String toString() {
        return "Asignatura{" +
                "nombre='" + nombre + '\'' +
                ", docente='" + docente + '\'' +
                '}';
    }
}
