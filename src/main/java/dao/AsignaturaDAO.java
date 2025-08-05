package dao;

import models.Asignatura;

public interface AsignaturaDAO {

    void registrarAsignatura(Asignatura asignatura);
    Asignatura buscarAsignatura(String nombre);

}
