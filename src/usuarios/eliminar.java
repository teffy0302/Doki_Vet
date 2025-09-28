/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class eliminar {

    // Configuración de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/doki_vet";
    private static final String USER = "root";   // tu usuario MySQL
    private static final String PASSWORD = "Teffa.0302";   // tu contraseña de MySQL

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el nombre del usuario que desea eliminar: ");
        String nombre = sc.nextLine();

        String sql = "DELETE FROM usuarios WHERE nombre=?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Usuario eliminado correctamente.");
            } else {
                System.out.println("No se encontró un usuario con el nombre: " + nombre);
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario -> " + e.getMessage());
        }
    }
}

