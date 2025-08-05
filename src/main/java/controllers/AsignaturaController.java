package controllers;

import dao.AsignaturaDAO;
import models.Asignatura;
import models.AsignaturaMixta;
import models.AsignaturaPractica;
import models.AsignaturaTeorica;
import views.BuscarView;
import views.RegistrarView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AsignaturaController {

    private final RegistrarView registrarView;
    private final BuscarView buscarView;
    private final AsignaturaDAO asignaturaDAO;

    public AsignaturaController(
            RegistrarView registrarView,
            BuscarView buscarView,
            AsignaturaDAO asignaturaDAO) {
        this.registrarView = registrarView;
        this.buscarView = buscarView;
        this.asignaturaDAO = asignaturaDAO;
    }

    public void configurarEventos() {
        registrarView.getBtnRegistrar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarAsignatura();
            }
        });

        buscarView.getBtnBuscar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarAsignatura();
            }
        });

        buscarView.getBtnLimpiar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarCampos();
            }
        });
    }

    private void registrarAsignatura() {
        String nombre = registrarView.getTxtNombre().getText().trim();
        String docente = registrarView.getTxtDocente().getText().trim();
        String tipo = (String) registrarView.getCbxTipo().getSelectedItem();
        if (nombre.isEmpty() || docente.isEmpty()) {
            registrarView.mostrarMensaje("Los campos no pueden estar vacíos");
        }

        Asignatura asignatura = null;
        if (tipo.equals("A. Práctica")) {
            double horasP = Double.parseDouble(registrarView.getTxtHorasP().getText());
            asignatura = new AsignaturaPractica(nombre, docente, horasP);
        } else if (tipo.equals("A. Teórica")) {
            double horasT = Double.parseDouble(registrarView.getTxtHorasT().getText());
            asignatura = new AsignaturaTeorica(nombre, docente, horasT);
        } else if (tipo.equals("A. Mixta")) {
            double horasT = Double.parseDouble(registrarView.getTxtHorasT().getText());
            double horasP = Double.parseDouble(registrarView.getTxtHorasP().getText());
            asignatura = new AsignaturaMixta(nombre, docente, horasT, horasP);
        }

        if (asignatura != null) {
            asignaturaDAO.registrarAsignatura(asignatura);
            registrarView.mostrarMensaje("Asignatura registrada");
            registrarView.limpiarCampos();
        }
    }

    private void buscarAsignatura() {
        String nombre = buscarView.getTxtNombre().getText().trim();
        if (nombre.isEmpty()) {
            buscarView.mostrarMensaje("Ingrese un nombre");
        }

        Asignatura asignatura = asignaturaDAO.buscarAsignatura(nombre);
        if (asignatura != null) {
            buscarView.getTxtDocente().setText(asignatura.getDocente());
            double cargaHoraria = asignatura.calcularCargaHoraria();
            String tipo;
            if (asignatura instanceof AsignaturaTeorica) {
                tipo = "A. Teórica";
            } else if (asignatura instanceof AsignaturaPractica) {
                tipo = "A. Práctica";
            } else {
                tipo = "A. Mixta";
            }
            buscarView.getTxtTipo().setText(tipo);
            buscarView.getTxtHora().setText(String.format("%.2f", cargaHoraria));
        } else {
            buscarView.mostrarMensaje("Asignatura no encontrada");
            buscarView.getTxtNombre().setText("");
        }
    }

    private void limpiarCampos() {
        buscarView.getTxtNombre().setText("");
        buscarView.getTxtDocente().setText("");
        buscarView.getTxtTipo().setText("");
        buscarView.getTxtHora().setText("");
    }
}
