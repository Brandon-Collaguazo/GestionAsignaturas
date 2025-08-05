package views;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrarView extends JInternalFrame {
    private JPanel pnlPrincipal;
    private JPanel pnlComp;
    private JTextField txtNombre;
    private JTextField txtHorasT;
    private JTextField txtHorasP;
    private JTextField txtDocente;
    private JComboBox<String> cbxTipo;
    private JButton btnRegistrar;


    public RegistrarView() {
        super("Registrar", true, true, true, true);
        setSize(500, 300);
        setContentPane(pnlPrincipal);
        cargarCombo();
        configurarListeners();
    }

    private void cargarCombo() {
        String[] opciones = {"A. Teórica", "A. Práctica", "A. Mixta"};
        cbxTipo.setModel(new DefaultComboBoxModel<>(opciones));
    }

    private void configurarListeners() {
        cbxTipo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String tipo = (String) cbxTipo.getSelectedItem();

                if (tipo.equals("A. Teórica")) {
                    txtHorasT.setEnabled(true);
                    txtHorasT.requestFocus();
                    txtHorasP.setEnabled(false);
                    txtHorasP.setText("");
                } else if (tipo.equals("A. Práctica")) {
                    txtHorasT.setEnabled(false);
                    txtHorasT.setText("");
                    txtHorasP.setEnabled(true);
                    txtHorasP.requestFocus();
                } else if (tipo.equals("A. Mixta")) {
                    txtHorasT.setEnabled(true);
                    txtHorasT.requestFocus();
                    txtHorasP.setEnabled(true);
                }
            }
        });
    }

    public void limpiarCampos() {
        txtNombre.setText("");
        txtDocente.setText("");
        txtHorasT.setText("");
        txtHorasP.setText("");
        cbxTipo.setSelectedIndex(0);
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

    public JTextField getTxtHorasT() {
        return txtHorasT;
    }

    public JTextField getTxtHorasP() {
        return txtHorasP;
    }

    public JTextField getTxtDocente() {
        return txtDocente;
    }

    public JComboBox<String> getCbxTipo() {
        return cbxTipo;
    }

    public JButton getBtnRegistrar() {
        return btnRegistrar;
    }

}
