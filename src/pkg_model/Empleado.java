/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg_model;

/*
Define lo que TODO empleado tiene en común
 */
public abstract class Empleado {
    protected int id;
    protected String nombre;
    protected String puesto;
    private double salarioBase; // encapsulado: solo se modifica mediante setSalarioBase()

    public static final double SALARIO_MINIMO = 0.0;

    public Empleado(int id, String nombre, String puesto, double salarioBase) throws SalarioInvalidoException {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        setSalarioBase(salarioBase);
    }

    /*
    Aplica la regla de negocio: el salario no puede ser negativo.
    throws SalarioInvalidoException si el valor es inválido.
     */
    public final void setSalarioBase(double salarioBase) throws SalarioInvalidoException {
        if (salarioBase < SALARIO_MINIMO) {
            throw new SalarioInvalidoException(
                    "El salario base no puede ser negativo (se recibió: " + salarioBase + ").");
        }
        this.salarioBase = salarioBase;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    /*
    Calcula el pago que le corresponde a este empleado
    */
    public abstract double calcularPago();

    /* Identifica el tipo concreto de empleado*/
    public abstract String getTipoEmpleado();
}
