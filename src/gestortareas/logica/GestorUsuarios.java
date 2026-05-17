/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestortareas.logica;

import gestortareas.datos.Almacen;
import gestortareas.modelo.Usuario;

public class GestorUsuarios {
     public static Usuario login(String usuario, String password) {
        return Almacen.buscarUsuario(usuario, password);
    }

    public static boolean registrar(String nombre, String usuario, String password) {
        if (Almacen.usuarioExiste(usuario)) {
            return false; // Usuario ya existe
        }
        Almacen.agregarUsuario(new Usuario(nombre, usuario, password));
        return true;
    }
}
