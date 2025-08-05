import controllers.AsignaturaController;
import dao.AsignaturaDAO;
import dao.AsignaturaDAOMemoria;
import views.BuscarView;
import views.Menu;
import views.RegistrarView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                AsignaturaDAO asignaturaDAO = new AsignaturaDAOMemoria();

                Menu menu = new Menu();

                RegistrarView registrarView = new RegistrarView();
                BuscarView buscarView = new BuscarView();

                AsignaturaController controller = new AsignaturaController(registrarView, buscarView, asignaturaDAO);
                controller.configurarEventos();

                menu.getItemRegistrar().addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (!registrarView.isVisible()) {
                            menu.getDesktopPane().add(registrarView);
                            registrarView.setVisible(true);
                        }
                    }
                });

                menu.getItemBuscar().addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (!buscarView.isVisible()) {
                            menu.getDesktopPane().add(buscarView);
                            buscarView.setVisible(true);
                        }
                    }
                });
            }
        });
    }

}
