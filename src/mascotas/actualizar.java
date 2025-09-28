/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mascotas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;
import java.util.Scanner;

public class actualizar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ID de la mascota a actualizar
        System.out.print("Ingrese el id_mascota para actualizar: ");
        int id_mascota = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        // Nuevos datos
        System.out.print("Ingrese nuevo nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese nueva especie: ");
        String especie = sc.nextLine();

        System.out.print("Ingrese nueva raza: ");
        String raza = sc.nextLine();

        System.out.print("Ingrese nueva fecha de nacimiento (yyyy-MM-dd): ");
        String fechaNacimiento = sc.nextLine();

        System.out.print("Ingrese nuevo id_usuario: ");
        int id_usuario = sc.nextInt();

        // Sentencia SQL
        String sql = "UPDATE mascotas SET nombre=?, especie=?, raza=?, edad=?, id_usuario=? WHERE id_mascota=?";

        try (Connection conexión = DriverManager.getConnection("jdbc:mysql://localhost:3306/doki_vet", "root", "Teffa.0302");
             PreparedStatement stmt = conexión.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setString(2, especie);
            stmt.setString(3, raza);

            // Convertir fecha
            stmt.setDate(4, Date.valueOf(fechaNacimiento));

            stmt.setInt(5, id_usuario);
            stmt.setInt(6, id_mascota);

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Mascota actualizada correctamente.");
            } else {
                System.out.println("No se encontró mascota con ID: " + id_mascota);
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar mascota -> " + e.getMessage());
        }
    }
}

