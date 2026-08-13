/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg_model;

/*se lanza cuando se intenta asignar a un empleado un salario base o un pago por hora menor al mínimo permitido, o un valor negativo*/
public class SalarioInvalidoException extends Exception {
    public SalarioInvalidoException(String mensaje){
        super(mensaje);
    }
}
