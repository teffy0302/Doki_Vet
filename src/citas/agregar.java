/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package citas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Time;
import java.util.Scanner;

public class agregar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir datos al usuario
        System.out.print("Ingrese fecha de la cita (yyyy-MM-dd): ");
        String fechaStr = sc.nextLine();

        System.out.print("Ingrese hora de la cita (HH:mm:ss): ");
        String horaStr = sc.nextLine();

        System.out.print("Ingrese motivo de la cita: ");
        String motivo = sc.nextLine();

        System.out.print("Ingrese ID de la mascota: ");
        int id_mascota = sc.nextInt();

        System.out.print("Ingrese ID del veterinario: ");
        int id_veterinario = sc.nextInt();

        // Consulta SQL para insertar una nueva cita
        String sql = "INSERT INTO citas (fecha, hora, motivo, id_mascota, id_veterinario) VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost:3306/doki_vet", "root", "Teffa.0302");
             PreparedStatement stmt = conexion.prepareStatement(sql)) {

            // Convertir la fecha y hora a formatos válidos para SQL
            stmt.setDate(1, Date.valueOf(fechaStr)); // yyyy-MM-dd
            stmt.setTime(2, Time.valueOf(horaStr));  // HH:mm:ss
            stmt.setString(3, motivo);
            stmt.setInt(4, id_mascota);
            stmt.setInt(5, id_veterinario);

            // Ejecutar la inserción
            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Cita agregada correctamente.");
            } else {
                System.out.println("No se pudo agregar la cita.");
            }

        } catch (SQLException e) {
            System.out.println("Error al agregar cita -> " + e.getMessage());
        }
    }
}
