package models;

import java.util.Objects;

public class AsignaturaMixta extends Asignatura {

    private double horasTeoricas;
    private double horasPracticas;

    public AsignaturaMixta(String nombre, String docente, double horasTeoricas, double horasPracticas) {
        super(nombre, docente);
        this.horasTeoricas = horasTeoricas;
        this.horasPracticas = horasPracticas;
    }

    @Override
    public double calcularCargaHoraria() {
        return (horasTeoricas + horasPracticas) / CANTIDAD_SEMANAS_SEMESTRE;
    }

    public double getHorasTeoricas() {
        return horasTeoricas;
    }

    public void setHorasTeoricas(double horasTeoricas) {
        this.horasTeoricas = horasTeoricas;
    }

    public double getHorasPracticas() {
        return horasPracticas;
    }

    public void setHorasPracticas(double horasPracticas) {
        this.horasPracticas = horasPracticas;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        AsignaturaMixta that = (AsignaturaMixta) o;
        return Double.compare(horasTeoricas, that.horasTeoricas) == 0 && Double.compare(horasPracticas, that.horasPracticas) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), horasTeoricas, horasPracticas);
    }

    @Override
    public String toString() {
        return "AsignaturaMixta{" +
                "horasTeoricas=" + horasTeoricas +
                ", horasPracticas=" + horasPracticas +
                '}';
    }
}
