/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package citas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class consultar {
    public static void main(String[] args) {
        try {
            // Conexión a la base de datos
            Connection conexión;
            conexión = DriverManager.getConnection("jdbc:mysql://localhost:3306/doki_vet", "root", "Teffa.0302");
            System.out.println("Conexión exitosa.");

            // Consulta SQL para traer todas las citas
            String sql = "SELECT id_citas, fecha, hora, motivo, id_mascota, id_veterinario FROM citas";
            Statement stmt = conexión.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            // Recorrer resultados y mostrarlos
            while (rs.next()) {
                int id_cita = rs.getInt("id_citas");
                java.sql.Date fecha = rs.getDate("fecha");
                java.sql.Time hora = rs.getTime("hora");
                String motivo = rs.getString("motivo");
                int id_mascota = rs.getInt("id_mascota");
                int id_veterinario = rs.getInt("id_veterinario");

                System.out.println("id_cita: " + id_cita +
                                   ", Fecha: " + fecha +
                                   ", Hora: " + hora +
                                   ", Motivo: " + motivo +
                                   ", id_mascota: " + id_mascota +
                                   ", id_veterinario: " + id_veterinario);
            }

            // Cerrar conexión
            conexión.close();
        } catch (SQLException e) {
            System.out.println("Error al consultar citas -> " + e.getMessage());
        }
    }
}

