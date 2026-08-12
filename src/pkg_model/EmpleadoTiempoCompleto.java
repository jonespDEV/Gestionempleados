/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg_model;


public class EmpleadoTiempoCompleto extends Empleado {
    private double bono;

    public EmpleadoTiempoCompleto(int id, String nombre, String puesto, double salarioBase, double bono)
            throws SalarioInvalidoException {
        super(id, nombre, puesto, salarioBase);
        this.bono = Math.max(bono, 0);
    }

    public double getBono() {
        return bono;
    }

    @Override
    public double calcularPago() {
        return getSalarioBase() + bono;
    }

    @Override
    public String getTipoEmpleado() {
        return "Tiempo Completo";
    }
}
