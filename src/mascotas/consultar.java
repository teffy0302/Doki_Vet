/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mascotas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class consultar {
    public static void main(String[] args) {
        try {
            // Conexión a la base de datos
            Connection conexión;
            conexión = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/doki_vet", "root", "Teffa.0302");

            // Consulta de todas las mascotas
            String sql = "SELECT id_mascota, nombre, especie, raza, edad, id_usuario FROM mascotas";
            Statement stmt = conexión.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // Mostrar resultados
            while (rs.next()) {
                int id_mascota = rs.getInt("id_mascota");
                String nombre = rs.getString("nombre");
                String especie = rs.getString("especie");
                String raza = rs.getString("raza");

                java.sql.Date edad = rs.getDate("edad");

                int id_usuario = rs.getInt("id_usuario");

                System.out.println("id_mascota: " + id_mascota +
                                   ", Nombre: " + nombre +
                                   ", Especie: " + especie +
                                   ", Raza: " + raza +
                                   ", Fecha Nacimiento: " + edad +
                                   ", id_usuario: " + id_usuario);
            }

            conexión.close();
        } catch (SQLException e) {
            System.out.println("Error al consultar mascotas -> " + e.getMessage());
        }
    }
}
