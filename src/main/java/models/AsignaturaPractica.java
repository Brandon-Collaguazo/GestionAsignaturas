package models;

import java.util.Objects;

public class AsignaturaPractica extends Asignatura {

    private double horasPracticas;

    public AsignaturaPractica(String nombre, String docente, double horasPracticas) {
        super(nombre, docente);
        this.horasPracticas = horasPracticas;
    }

    @Override
    public double calcularCargaHoraria() {
        return horasPracticas / CANTIDAD_SEMANAS_SEMESTRE;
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
        AsignaturaPractica that = (AsignaturaPractica) o;
        return horasPracticas == that.horasPracticas;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), horasPracticas);
    }

    @Override
    public String toString() {
        return "AsignaturaPractica{" +
                "horasPracticas=" + horasPracticas +
                '}';
    }
}
