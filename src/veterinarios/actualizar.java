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

public class actualizar {
    private static final String URL = "jdbc:mysql://localhost:3306/doki_vet";
    private static final String USER = "root"; //tu usuario mySQL
    private static final String PASSWORD = "Teffa.0302"; //tu contraseña mySQL

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedimos el ID del veterinario que se quiere actualizar
        System.out.print("Ingrese el id_veterinario del veterinario a actualizar: ");
        int id_veterinario = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        // Nuevos datos
        System.out.print("Ingrese el nuevo nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la nueva especialidad: ");
        String especialidad = sc.nextLine();

        System.out.print("Ingrese el nuevo teléfono: ");
        String telefono = sc.nextLine();

        // Consulta SQL para actualizar
        String sql = "UPDATE veterinarios SET nombre=?, especialidad=?, telefono=? WHERE id_veterinario=?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setString(2, especialidad);
            stmt.setString(3, telefono);
            stmt.setInt(4, id_veterinario);

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Veterinario actualizado correctamente.");
            } else {
                System.out.println("No se encontró un veterinario con el id_veterinario: " + id_veterinario);
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar veterinario -> " + e.getMessage());
        }
    }
}
