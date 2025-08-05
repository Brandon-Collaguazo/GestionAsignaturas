package models;

import java.util.Objects;

public class AsignaturaTeorica extends Asignatura {

    private double horasTeoricas;

    public AsignaturaTeorica(String nombre, String docente, double horasTeoricas) {
        super(nombre, docente);
        this.horasTeoricas = horasTeoricas;
    }

    @Override
    public double calcularCargaHoraria() {
        return this.horasTeoricas / CANTIDAD_SEMANAS_SEMESTRE;
    }

    public double getHorasTeoricas() {
        return horasTeoricas;
    }

    public void setHorasTeoricas(double horasTeoricas) {
        this.horasTeoricas = horasTeoricas;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        AsignaturaTeorica that = (AsignaturaTeorica) o;
        return horasTeoricas == that.horasTeoricas;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), horasTeoricas);
    }

    @Override
    public String toString() {
        return "AsignaturaTeorica{" +
                "horasTeoricas=" + horasTeoricas +
                '}';
    }
}
