/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veterinarios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class consultar {
    private static final String URL = "jdbc:mysql://localhost:3306/doki_vet";
    private static final String USER = "root"; // tu usuario MySQL
    private static final String PASSWORD = "Teffa.0302"; // tu contraseña MySQL

    public static void main(String[] args) {
        // Consulta SQL para obtener todos los veterinarios
        String sql = "SELECT * FROM veterinarios";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            // Recorremos los resultados
            while (rs.next()) {
                int id_veterinario = rs.getInt("id_veterinario");
                String nombre = rs.getString("nombre");
                String especialidad = rs.getString("especialidad");
                String telefono = rs.getString("telefono");

                System.out.println("id_veterinario: " + id_veterinario +
                        " | Nombre: " + nombre +
                        " | Especialidad: " + especialidad +
                        " | Teléfono: " + telefono);
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar veterinarios -> " + e.getMessage());
        }
    }
}
