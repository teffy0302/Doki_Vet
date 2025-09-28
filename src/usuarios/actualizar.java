/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class actualizar {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/doki_vet"; 
        String user = "root";  // tu usuario MySQL
        String password = "Teffa.0302";  // tu contraseña MySQL

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Conexión exitosa.");

            // Consulta SQL para actualizar usuario
            String sql = "UPDATE usuarios SET nombre=?, correo=?, contraseña=?, rol=? WHERE id_usuario=?";

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                // Valores a actualizar (ejemplo)
                stmt.setString(1, "Ana López");
                stmt.setString(2, "ana@example.com");
                stmt.setString(3, "nueva123"); // contraseña
                stmt.setString(4, "admin"); 
                stmt.setInt(5, 1); // ID del usuario que se actualizó

                int filas = stmt.executeUpdate();

                if (filas > 0) {
                    System.out.println("Usuario actualizado correctamente.");
                } else {
                    System.out.println("No se encontró el usuario con ese ID.");
                }

            } catch (SQLException e) {
                System.out.println("Error al actualizar usuario -> " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Error de conexión -> " + e.getMessage());
        }
    }
}

