/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class consultar {

    // Datos de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/doki_vet";
    private static final String USER = "root";   // tu usuario MySQL
    private static final String PASSWORD = "Teffa.0302";   // tu contraseña MySQL

    // Conectar a la base de datos
    public static Connection conectar() {
        Connection conexión = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexión = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa.");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver JDBC no encontrado -> " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error de conexión -> " + e.getMessage());
        }
        return conexión;
    }

    // Método para consultar usuarios
    public static void listarUsuarios() {
        String sql = "SELECT id_usuario, nombre, correo, contraseña, rol FROM usuarios";
        
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            System.out.println("Lista de usuarios registrados:");
            while (rs.next()) {
                int id_usuario = rs.getInt("id_usuario");
                String nombre = rs.getString("nombre");
                String correo = rs.getString("correo");
                String contraseña = rs.getString("contraseña");
                String rol = rs.getString("rol");
                
                System.out.println(
                    "id_usuario: " + id_usuario +
                    " | nombre: " + nombre +
                    " | correo: " + correo +
                    " | contraseña: " + contraseña +
                    " | rol: " + rol 
                );
            }
            
        } catch (SQLException e) {
            System.out.println("Error al consultar usuarios -> " + e.getMessage());
        }
    }

    // Main para probar
    public static void main(String[] args) {
        listarUsuarios();
    }
}

