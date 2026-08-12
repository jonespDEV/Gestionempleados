/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg_model;

public class EmpleadoPorHoras extends Empleado {
    public static final int MAX_HORAS_PERIODO = 240;

    private int horasTrabajadas;
    private double pagoPorHora;

    public EmpleadoPorHoras(int id, String nombre, String puesto, double salarioBase,
            int horasTrabajadas, double pagoPorHora) throws SalarioInvalidoException, HorasInvalidasException {
        super(id, nombre, puesto, salarioBase);
        setHorasTrabajadas(horasTrabajadas);
        setPagoPorHora(pagoPorHora);
    }

    public final void setHorasTrabajadas(int horasTrabajadas) throws HorasInvalidasException {
        if (horasTrabajadas < 0 || horasTrabajadas > MAX_HORAS_PERIODO) {
            throw new HorasInvalidasException(
                    "Las horas trabajadas deben estar entre 0 y " + MAX_HORAS_PERIODO
                            + " (se recibió: " + horasTrabajadas + ").");
        }
        this.horasTrabajadas = horasTrabajadas;
    }

    public final void setPagoPorHora(double pagoPorHora) throws SalarioInvalidoException {
        if (pagoPorHora < 0) {
            throw new SalarioInvalidoException("El pago por hora no puede ser negativo.");
        }
        this.pagoPorHora = pagoPorHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public double getPagoPorHora() {
        return pagoPorHora;
    }

    @Override
    public double calcularPago() {
        return horasTrabajadas * pagoPorHora;
    }

    @Override
    public String getTipoEmpleado() {
        return "Por Horas";
    }
}
