/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;
import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author USER
 */
public class Conexiobase {
     Connection conectar = null;

    String usuario = "postgres";
    String contraseña = "951753";
    String bd = "gestor_tareas";
    String ip = "localhost";
    String puerto = "5432";

    String cadena = "jdbc:postgresql://" + ip + ":" + puerto + "/" + bd;

    public Connection establecerConexion() {

        try {

            Class.forName("org.postgresql.Driver");

            conectar = DriverManager.getConnection(cadena, usuario, contraseña);

            System.out.println("Conexión exitosa");

        } catch (Exception e) {

            System.out.println("Error en conexión: " + e.toString());

        }

        return conectar;
    }
}

