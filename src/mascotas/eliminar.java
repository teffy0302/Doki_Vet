/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mascotas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class eliminar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ID de la mascota a eliminar
        System.out.print("Ingrese el id_mascota que se va a eliminar: ");
        int id_mascota = sc.nextInt();

        // Sentencia SQL
        String sql = "DELETE FROM mascotas WHERE id_mascota=?";

        try (Connection conexion = DriverManager.getConnection("jdbc:mysql://localhost:3306/doki_vet", "root", "Teffa.0302");
             PreparedStatement stmt = conexion.prepareStatement(sql)) {

            stmt.setInt(1, id_mascota);

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                System.out.println("Mascota eliminada correctamente.");
            } else {
                System.out.println("No se encontró mascota con ID: " + id_mascota);
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar mascota -> " + e.getMessage());
        }
    }
}

