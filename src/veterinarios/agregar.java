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

// Datos de conexión a MySQL
public class agregar {
    private static final String URL = "jdbc:mysql://localhost:3306/doki_vet";
    private static final String USER = "root"; // tu usuario MySQL
    private static final String PASSWORD = "Teffa.0302"; // tu contraseña MySQL

   // Método para agregar
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Especialidad: ");
        String especialidad = sc.nextLine();
        System.out.print("Telefono: ");
        String telefono = sc.nextLine();

        String sql = "INSERT INTO veterinarios (nombre, especialidad, telefono) VALUES (?, ?, ?)";

// Método para conectar
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setString(2, especialidad);
            stmt.setString(3, telefono);

            stmt.executeUpdate();
            System.out.println("Veterinario agregado con éxito.");

        } catch (SQLException e) {
            System.out.println("Error al agregar veterinario -> " + e.getMessage());
        }
    }
}
