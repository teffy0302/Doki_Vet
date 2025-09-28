/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuarios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class agregar {

    // Datos de conexión a MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/doki_vet"; 
    private static final String USER = "root";   // tu usuario MySQL
    private static final String PASSWORD = "Teffa.0302";   // tu contraseña MySQL

    // Método para conectar
    public static Connection conectar() {
        Connection conexión = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexión = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa.");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el Driver JDBC -> " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error al conectar -> " + e.getMessage());
        }
        return conexión;
    }

    // Método para agregar usuario
    public static void agregarUsuario(String nombre, String correo, String contraseña, String rol) {
        String sql = "INSERT INTO usuarios (nombre, correo, contraseña, rol) VALUES ( ?, ?, ?, ?)";
        
        try (Connection con = conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, nombre);
            ps.setString(2, correo);
            ps.setString(3, contraseña);
            
            // Validar rol (solo "administrador" o "cliente")
            if (!rol.equalsIgnoreCase("admin") && !rol.equalsIgnoreCase("cliente")) {
                rol = "cliente";
            }
            ps.setString(4, rol.toLowerCase());
            
            ps.executeUpdate();
            System.out.println("Usuario agregado correctamente.");
            
        } catch (SQLException e) {
            System.out.println("Error al agregar usuario -> " + e.getMessage());
        }
    }

    // Método main para probar
    public static void main(String[] args) {
        // Ejemplo: insertar administrador
        agregarUsuario("Juan Perez", "juan@example.com", "12345", "admin");

        // Ejemplo: insertar cliente
        agregarUsuario("Ana López", "ana@example.com", "abcde", "cliente");
    }
}

