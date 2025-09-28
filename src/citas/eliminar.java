/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package citas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class eliminar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir ID de la cita
        System.out.print("Ingrese el ID de la cita a eliminar: ");
        int id_cita = sc.nextInt();

        // Consulta SQL para eliminar
        String sql = "DELETE FROM citas WHERE id_citas=?";

        try (Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost:3306/doki_vet", "root", "Teffa.0302");
             PreparedStatement stmt = conexion.prepareStatement(sql)) {

            // Pasar el ID a la consulta
            stmt.setInt(1, id_cita);

            // Ejecutar eliminación
            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Cita eliminada correctamente.");
            } else {
                System.out.println("No se encontró cita con ID: " + id_cita);
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar cita -> " + e.getMessage());
        }
    }
}

