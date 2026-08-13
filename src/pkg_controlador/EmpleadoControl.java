/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg_controlador;

import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import pkg_model.*;
import pkg_vista.EmpleadoVista;

/*
 * Controlador de la ventana de Gestión de Empleados. Lee los datos
 * capturados en la vista, construye la entidad concreta
 * @author oba
 */
public class EmpleadoControl {
    private EmpleadoVista vista;
    private DAOEmpleado dao;
    private ArrayList<Empleado> empleadosCargados; // último resultado de consultarDatos()

    public EmpleadoControl(EmpleadoVista vista){
        this.vista = vista;
        this.dao = new DAOEmpleado();
        this.empleadosCargados = new ArrayList<>();

        this.vista.btnGuardar.addActionListener(e -> guardarDatos());
        this.vista.btnConsultar.addActionListener(e -> consultarDatos());
        this.vista.btnActualizar.addActionListener(e -> actualizarDatos());
        this.vista.btnEliminar.addActionListener(e -> eliminarDatos());
        this.vista.tabla.getSelectionModel().addListSelectionListener(e -> seleccionarDatos());

        consultarDatos();
    }

    private Empleado construirEmpleadoDesdeFormulario(int id)
            throws NumberFormatException, SalarioInvalidoException, HorasInvalidasException {

        String nombre = vista.txtNombre.getText().trim();
        String puesto = vista.txtPuesto.getText().trim();
        double salarioBase = Double.parseDouble(vista.txtSalarioBase.getText().trim());
        String tipo = (String) vista.cbTipo.getSelectedItem();

        if ("Por Horas".equals(tipo)) {
            int horas = Integer.parseInt(vista.txtHoras.getText().trim());
            double pagoPorHora = Double.parseDouble(vista.txtPagoHora.getText().trim());
            return new EmpleadoPorHoras(id, nombre, puesto, salarioBase, horas, pagoPorHora);
        } else {
            double bono = vista.txtBono.getText().trim().isEmpty()
                    ? 0 : Double.parseDouble(vista.txtBono.getText().trim());
            return new EmpleadoTiempoCompleto(id, nombre, puesto, salarioBase, bono);
        }
    }

    public void guardarDatos(){
        try{
            if (vista.txtNombre.getText().trim().isEmpty() || vista.txtPuesto.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Completa el nombre y el puesto.");
                return;
            }

            Empleado empleado = construirEmpleadoDesdeFormulario(0);
            dao.insertar(empleado);

            limpiarFormulario();
            JOptionPane.showMessageDialog(vista, "EMPLEADO GUARDADO: " + empleado.getNombre()
                    + " (" + empleado.getTipoEmpleado() + ")");
            consultarDatos();

        }catch(SalarioInvalidoException | HorasInvalidasException ex){
            JOptionPane.showMessageDialog(vista, ex.getMessage());
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(vista, "Revisa que salario, horas y pago por hora sean números válidos.");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(vista, "Error al guardar: " + ex.getMessage());
        }
    }

    public void consultarDatos(){
        try{
            empleadosCargados = dao.obtenerTodos();
            vista.modeloTabla.setRowCount(0);
            for (Empleado e : empleadosCargados) {
                vista.modeloTabla.addRow(new Object[]{
                    e.getId(),
                    e.getTipoEmpleado(),
                    e.getNombre(),
                    e.getPuesto(),
                    e.getSalarioBase(),
                    e.calcularPago()
                });
            }
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(vista, "Error al consultar: " + ex.getMessage());
        }
    }

    /*carga sus datos completos en el formulario. */
    public void seleccionarDatos(){
        int fila = vista.tabla.getSelectedRow();
        if (fila < 0) return;

        int id = (int) vista.tabla.getValueAt(fila, 0);
        Empleado seleccionado = null;
        for (Empleado e : empleadosCargados) {
            if (e.getId() == id) {
                seleccionado = e;
                break;
            }
        }
        if (seleccionado == null) return;

        vista.idSeleccionado = seleccionado.getId();
        vista.txtNombre.setText(seleccionado.getNombre());
        vista.txtPuesto.setText(seleccionado.getPuesto());
        vista.txtSalarioBase.setText(String.valueOf(seleccionado.getSalarioBase()));

        if (seleccionado instanceof EmpleadoPorHoras) {
            EmpleadoPorHoras eph = (EmpleadoPorHoras) seleccionado;
            vista.cbTipo.setSelectedItem("Por Horas");
            vista.txtHoras.setText(String.valueOf(eph.getHorasTrabajadas()));
            vista.txtPagoHora.setText(String.valueOf(eph.getPagoPorHora()));
        } else if (seleccionado instanceof EmpleadoTiempoCompleto) {
            EmpleadoTiempoCompleto etc = (EmpleadoTiempoCompleto) seleccionado;
            vista.cbTipo.setSelectedItem("Tiempo Completo");
            vista.txtBono.setText(String.valueOf(etc.getBono()));
        }
    }

    public void actualizarDatos(){
        try{
            if (vista.idSeleccionado == -1) {
                JOptionPane.showMessageDialog(vista, "Selecciona un empleado de la tabla primero.");
                return;
            }

            Empleado empleado = construirEmpleadoDesdeFormulario(vista.idSeleccionado);
            dao.actualizar(empleado);

            vista.idSeleccionado = -1;
            limpiarFormulario();
            JOptionPane.showMessageDialog(vista, "EMPLEADO ACTUALIZADO: " + empleado.getNombre());
            consultarDatos();

        }catch(SalarioInvalidoException | HorasInvalidasException ex){
            JOptionPane.showMessageDialog(vista, ex.getMessage());
        }catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(vista, "Revisa que salario, horas y pago por hora sean números válidos.");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(vista, "Error al actualizar: " + ex.getMessage());
        }
    }

    public void eliminarDatos(){
        try{
            if (vista.idSeleccionado == -1) {
                JOptionPane.showMessageDialog(vista, "Selecciona un empleado de la tabla primero.");
                return;
            }
            int confirmacion = JOptionPane.showConfirmDialog(vista,
                    "¿Seguro que quieres eliminar este empleado?", "Confirmar",
                    JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                dao.eliminar(vista.idSeleccionado);
                vista.idSeleccionado = -1;
                limpiarFormulario();
                JOptionPane.showMessageDialog(vista, "Empleado eliminado.");
                consultarDatos();
            }
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(vista, "Error al eliminar: " + ex.getMessage());
        }
    }

    private void limpiarFormulario(){
        vista.txtNombre.setText("");
        vista.txtPuesto.setText("");
        vista.txtSalarioBase.setText("");
        vista.txtBono.setText("");
        vista.txtHoras.setText("");
        vista.txtPagoHora.setText("");
    }
}
