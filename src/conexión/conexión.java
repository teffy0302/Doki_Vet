/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conexión;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexión {
    
    // Parámetros de conexión
    private static final String URL = "jdbc:mysql://localhost:3306/doki_vet";
    private static final String USER = "root";  // Cambiar por tu usuario
    private static final String PASSWORD = "Teffa.0302";  // Cambiar por tu contraseña

    // Método para obtener conexión
    public static Connection conectar() {
        Connection conexión = null;
        try {
            // Cargar el driver JDBC
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Establecer conexión
            conexión = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexión exitosa a la base de datos.");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el Driver JDBC: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
        return conexión;
    }

    // Método principal para probar conexión
    public static void main(String[] args) {
        Connection con = conexión.conectar();
        if (con != null) {
            try {
                con.close();
                System.out.println("Conexión cerrada correctamente.");
            } catch (SQLException e) {
                System.out.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
}
