/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg_model;
import java.sql.*;
import java.util.ArrayList;

public class DAOEmpleado {
    private final String URL="jdbc:mysql://localhost:3306/gestionempleadosdb";
    private final String USER="root";
    private final String PASS="1234";

    /* Registra un nuevo empleado*/
    public void insertar(Empleado e) throws SQLException{
        String sql="INSERT INTO empleado(tipo, nombre, puesto, salario_base, bono, horas_trabajadas, pago_por_hora) "
                + "VALUES (?,?,?,?,?,?,?)";
        try(Connection conn=DriverManager.getConnection(URL,USER,PASS);
                PreparedStatement stmt=conn.prepareStatement(sql)){
            stmt.setString(1, e.getTipoEmpleado());
            stmt.setString(2, e.getNombre());
            stmt.setString(3, e.getPuesto());
            stmt.setDouble(4, e.getSalarioBase());

            if (e instanceof EmpleadoTiempoCompleto) {
                EmpleadoTiempoCompleto etc = (EmpleadoTiempoCompleto) e;
                stmt.setDouble(5, etc.getBono());
                stmt.setNull(6, Types.INTEGER);
                stmt.setNull(7, Types.DOUBLE);
            } else if (e instanceof EmpleadoPorHoras) {
                EmpleadoPorHoras eph = (EmpleadoPorHoras) e;
                stmt.setNull(5, Types.DOUBLE);
                stmt.setInt(6, eph.getHorasTrabajadas());
                stmt.setDouble(7, eph.getPagoPorHora());
            }
            stmt.executeUpdate();
        }
    }

    /*Consulta todos los empleados registrados*/
    public ArrayList<Empleado> obtenerTodos() throws SQLException{
        ArrayList<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleado";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                try {
                    lista.add(construirDesdeFila(rs));
                } catch (SalarioInvalidoException | HorasInvalidasException ex) {
                    System.err.println("Registro inválido omitido (id=" + rs.getInt("id") + "): " + ex.getMessage());
                }
            }
        }
        return lista;
    }


    /*Reconstruye el objeto Empleado concreto (polimorfismo)*/
    private Empleado construirDesdeFila(ResultSet rs) throws SQLException, SalarioInvalidoException, HorasInvalidasException {
        int id = rs.getInt("id");
        String tipo = rs.getString("tipo");
        String nombre = rs.getString("nombre");
        String puesto = rs.getString("puesto");
        double salarioBase = rs.getDouble("salario_base");

        if ("Tiempo Completo".equals(tipo)) {
            double bono = rs.getDouble("bono");
            return new EmpleadoTiempoCompleto(id, nombre, puesto, salarioBase, bono);
        } else {
            int horas = rs.getInt("horas_trabajadas");
            double pagoPorHora = rs.getDouble("pago_por_hora");
            return new EmpleadoPorHoras(id, nombre, puesto, salarioBase, horas, pagoPorHora);
        }
    }
}
