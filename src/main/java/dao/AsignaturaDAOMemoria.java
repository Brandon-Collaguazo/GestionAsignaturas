package dao;

import models.Asignatura;
import models.AsignaturaMixta;
import models.AsignaturaPractica;
import models.AsignaturaTeorica;

import java.util.ArrayList;
import java.util.List;

public class AsignaturaDAOMemoria implements AsignaturaDAO {

    private List<Asignatura> asignaturas;

    public AsignaturaDAOMemoria() {
        this.asignaturas = new ArrayList<>();
        cargarAsignaturas();
    }

    private void cargarAsignaturas() {
        AsignaturaTeorica calculo = new AsignaturaTeorica("Cálculo Integral", "Diego Urgiles", 200);
        registrarAsignatura(calculo);
        AsignaturaPractica electro = new AsignaturaPractica("Electrotecnia", "Giovanni Sagbay", 300);
        registrarAsignatura(electro);
        AsignaturaMixta poo = new AsignaturaMixta("Programación", "Gabriel León", 32, 400);
        registrarAsignatura(poo);
    }

    @Override
    public void registrarAsignatura(Asignatura asignatura) {
        asignaturas.add(asignatura);
    }

    @Override
    public Asignatura buscarAsignatura(String nombre) {
        for (Asignatura asignatura : asignaturas) {
            if (asignatura.getNombre().equalsIgnoreCase(nombre)) {
                return asignatura;
            }
        }
        return null;
    }
}
