/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mascotas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date; // para sql.Date
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class agregar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Datos de conexión
            Connection conexión;
            conexión = DriverManager.getConnection( 
                    "jdbc:mysql://localhost:3306/doki_vet", "root", "Teffa.0302");

            // Solicitar datos
            System.out.print("Nombre de la mascota: ");
            String nombre = sc.nextLine();

            System.out.print("Especie: ");
            String especie = sc.nextLine();

            System.out.print("Raza: ");
            String raza = sc.nextLine();

            // Fecha en formato dd-MM-yyyy (ejemplo: 31-07-2024)
            System.out.print("Edad (fecha nacimiento en formato dd-MM-yyyy): ");
            String fechaStr = sc.nextLine();

            // Convertir String -> LocalDate con formato personalizado
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate fechaLocal = LocalDate.parse(fechaStr, formatter);

            // Convertir LocalDate -> java.sql.Date para MySQL
            Date fechaSQL = Date.valueOf(fechaLocal);

            System.out.print("id_usuario: ");
            int id_usuario = sc.nextInt();

            // Insertar datos
            String sql = "INSERT INTO mascotas (nombre, especie, raza, edad, id_usuario) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = conexión.prepareStatement(sql);
            stmt.setString(1, nombre);
            stmt.setString(2, especie);
            stmt.setString(3, raza);
            stmt.setDate(4, fechaSQL);
            stmt.setInt(5, id_usuario);

            int filas = stmt.executeUpdate();
            if (filas > 0) {
                System.out.println("Mascota agregada correctamente.");
            }

            conexión.close();
        } catch (SQLException e) {
            System.out.println("Error en la base de datos -> " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error -> " + e.getMessage());
        }
    }
}

