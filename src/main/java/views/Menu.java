package views;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Menu extends JFrame {

    private JDesktopPane desktopPane;

    private JMenuBar menuBar;

    private JMenu menuAsignatura;
    private JMenu menuSalir;

    private JMenuItem itemRegistrar;
    private JMenuItem itemBuscar;
    private JMenuItem itemSalir;

    public Menu() {
        initComponents();
        configurarListeners();
    }

    private void initComponents() {
        desktopPane = new JDesktopPane();

        menuBar = new JMenuBar();

        menuAsignatura = new JMenu("Asignatura");
        menuSalir = new JMenu("Salir");

        itemRegistrar = new JMenuItem("Registrar asignatura");
        itemBuscar = new JMenuItem("Buscar asignatura");
        itemSalir = new JMenuItem("Salir del programa");

        menuBar.add(menuAsignatura);
        menuBar.add(menuSalir);

        menuAsignatura.add(itemRegistrar);
        menuAsignatura.add(itemBuscar);

        menuSalir.add(itemSalir);

        setTitle("Gestión de Asignaturas :D");
        setJMenuBar(menuBar);
        setContentPane(desktopPane);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    private void configurarListeners() {
        itemSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int respuesta = JOptionPane.showConfirmDialog(
                        Menu.this,
                        "¿Está seguro que desea salir del programa?",
                        "Confirmar",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.QUESTION_MESSAGE
                );

                if (respuesta == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
    }

    public JDesktopPane getDesktopPane() {
        return desktopPane;
    }

    public void setDesktopPane(JDesktopPane desktopPane) {
        this.desktopPane = desktopPane;
    }

    public JMenu getMenuAsignatura() {
        return menuAsignatura;
    }

    public void setMenuAsignatura(JMenu menuAsignatura) {
        this.menuAsignatura = menuAsignatura;
    }

    public JMenu getMenuSalir() {
        return menuSalir;
    }

    public void setMenuSalir(JMenu menuSalir) {
        this.menuSalir = menuSalir;
    }

    public JMenuItem getItemRegistrar() {
        return itemRegistrar;
    }

    public void setItemRegistrar(JMenuItem itemRegistrar) {
        this.itemRegistrar = itemRegistrar;
    }

    public JMenuItem getItemBuscar() {
        return itemBuscar;
    }

    public void setItemBuscar(JMenuItem itemBuscar) {
        this.itemBuscar = itemBuscar;
    }

    public JMenuItem getItemSalir() {
        return itemSalir;
    }

    public void setItemSalir(JMenuItem itemSalir) {
        this.itemSalir = itemSalir;
    }
}
