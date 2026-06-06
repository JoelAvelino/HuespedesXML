package Controlador;

import Modelo.ArchivoXML;
import Modelo.Huesped;
import Vista.HuespedVista;
import javax.swing.JOptionPane;

public class HuespedControlador {

    private HuespedVista vista;
    private ArchivoXML archivo;

    public HuespedControlador(HuespedVista vista) {

        this.vista = vista;
        archivo = new ArchivoXML();
    }

    public void guardar() {

        try {

            Huesped h = new Huesped(
                    Integer.parseInt(vista.txtId.getText()),
                    vista.txtNombre.getText(),
                    vista.txtApellidos.getText(),
                    vista.txtProcedencia.getText()
            );

            archivo.guardar(h);

            JOptionPane.showMessageDialog(
                    null,
                    "Huésped guardado");

            limpiar();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Datos inválidos");
        }
    }

    public void listar() {

        vista.txtAreaDatos.setText(
                archivo.leer());
    }

    public void limpiar() {

        vista.txtId.setText("");
        vista.txtNombre.setText("");
        vista.txtApellidos.setText("");
        vista.txtProcedencia.setText("");
    }
}