package views;

import javax.swing.*;

public class BuscarView extends JInternalFrame {
    private JPanel pnlPrincipal;
    private JPanel pnlComp;
    private JTextField txtNombre;
    private JTextField txtTipo;
    private JTextField txtDocente;
    private JTextField txtHora;
    private JButton btnBuscar;
    private JButton btnLimpiar;

    public BuscarView() {
        super("Buscar", true, true, true, true);
        setSize(600, 300);
        setContentPane(pnlPrincipal);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public JPanel getPnlPrincipal() {
        return pnlPrincipal;
    }

    public JPanel getPnlComp() {
        return pnlComp;
    }

    public JTextField getTxtNombre() {
        return txtNombre;
    }

    public JTextField getTxtTipo() {
        return txtTipo;
    }

    public JTextField getTxtDocente() {
        return txtDocente;
    }

    public JTextField getTxtHora() {
        return txtHora;
    }

    public JButton getBtnBuscar() {
        return btnBuscar;
    }

    public JButton getBtnLimpiar() {
        return btnLimpiar;
    }
}
