/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg_model;

/*
regla de negociose lanza cuando las horas
trabajadas de un EmpleadoPorHoras son negativas o exceden el máximo
 */
public class HorasInvalidasException extends Exception {
    public HorasInvalidasException(String mensaje){
        super(mensaje);
    }
}
