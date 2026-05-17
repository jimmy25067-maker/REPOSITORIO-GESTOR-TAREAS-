/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestortareas.datos;

import gestortareas.modelo.Tarea;
import gestortareas.modelo.Usuario;
import java.util.ArrayList;
public class Almacen {
    private static ArrayList<Tarea> tareas = new ArrayList<>();
    private static ArrayList<Usuario> usuarios = new ArrayList<>();
    private static int contadorId = 1;

    // Usuario admin por defecto
    static {
        usuarios.add(new Usuario("Administrador", "admin", "1234"));
    }

    // ── TAREAS ──
    public static void agregarTarea(Tarea t) {
        tareas.add(t);
    }

    public static ArrayList<Tarea> getTareas() {
        return tareas;
    }

    public static int getNuevoId() {
        return contadorId++;
    }

    public static Tarea buscarTareaPorId(int id) {
        for (Tarea t : tareas) {
            if (t.getId() == id) return t;
        }
        return null;
    }

    public static void eliminarTarea(int id) {
        tareas.removeIf(t -> t.getId() == id);
    }

    // ── USUARIOS ──
    public static void agregarUsuario(Usuario u) {
        usuarios.add(u);
    }

    public static ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public static Usuario buscarUsuario(String usuario, String password) {
        for (Usuario u : usuarios) {
            if (u.getUsuario().equals(usuario) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    public static boolean usuarioExiste(String usuario) {
        for (Usuario u : usuarios) {
            if (u.getUsuario().equals(usuario)) return true;
        }
        return false;
    }
}
