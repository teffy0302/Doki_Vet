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

public class actualizar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir el ID de la cita a actualizar
        System.out.print("Ingrese el ID de la cita a actualizar: ");
        int id_cita = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        // Pedir nuevos datos
        System.out.print("Ingrese nueva fecha (yyyy-MM-dd): ");
        String fechaStr = sc.nextLine();

        System.out.print("Ingrese nueva hora (HH:mm:ss): ");
        String horaStr = sc.nextLine();

        System.out.print("Ingrese nuevo motivo: ");
        String motivo = sc.nextLine();

        System.out.print("Ingrese nuevo ID de mascota: ");
        int id_mascota = sc.nextInt();

        System.out.print("Ingrese nuevo ID de veterinario: ");
        int id_veterinario = sc.nextInt();

        // Consulta SQL para actualizar
        String sql = "UPDATE citas SET fecha=?, hora=?, motivo=?, id_mascota=?, id_veterinario=? WHERE id_citas=?";

        try (Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost:3306/doki_vet", "root", "Teffa.0302");
             PreparedStatement stmt = conexion.prepareStatement(sql)) {

            // Asignar valores a la consulta
            stmt.setDate(1, Date.valueOf(fechaStr));
            stmt.setTime(2, Time.valueOf(horaStr));
            stmt.setString(3, motivo);
            stmt.setInt(4, id_mascota);
            stmt.setInt(5, id_veterinario);
            stmt.setInt(6, id_cita);

            // Ejecutar actualización
            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Cita actualizada correctamente.");
            } else {
                System.out.println("No se encontró cita con ID: " + id_cita);
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar cita -> " + e.getMessage());
        }
    }
}

