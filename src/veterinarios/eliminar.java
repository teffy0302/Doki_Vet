/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package veterinarios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class eliminar {
    private static final String URL = "jdbc:mysql://localhost:3306/doki_vet";
    private static final String USER = "root"; //tu usuario mySQL
    private static final String PASSWORD = "Teffa.0302"; //tu contraseña mySQL

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedimos el teléfono para eliminar
        System.out.print("Ingrese el telefono del veterinario a eliminar: ");
        String telefono = sc.nextLine();

        // Consulta SQL para eliminar
        String sql = "DELETE FROM veterinarios WHERE telefono=?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, telefono);

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Veterinario eliminado correctamente.");
            } else {
                System.out.println("No se encontró un veterinario con el telefono: " + telefono);
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar veterinario -> " + e.getMessage());
        }
    }
}

