/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg_main;

import pkg_controlador.EmpleadoControl;
import pkg_vista.EmpleadoVista;

/**
 *
 * @author oba
 */
public class Main {

    public static void main(String[] args) {
        /*toda la wea logica va aqui*/
        javax.swing.SwingUtilities.invokeLater(() -> {
            EmpleadoVista vista = new EmpleadoVista();
            new EmpleadoControl(vista);
            vista.setLocationRelativeTo(null);
            vista.setVisible(true);
        });
    }
}
