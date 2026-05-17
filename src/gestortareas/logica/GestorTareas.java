/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestortareas.logica;

import gestortareas.datos.Almacen;
import gestortareas.modelo.Tarea;
import java.util.ArrayList;
public class GestorTareas {
    public static void crearTarea(String titulo, String descripcion, String prioridad) {
        int id = Almacen.getNuevoId();
        Tarea nueva = new Tarea(id, titulo, descripcion, prioridad);
        Almacen.agregarTarea(nueva);
    }

    public static ArrayList<Tarea> obtenerTodas() {
        return Almacen.getTareas();
    }

    public static ArrayList<Tarea> obtenerPendientes() {
        ArrayList<Tarea> pendientes = new ArrayList<>();
        for (Tarea t : Almacen.getTareas()) {
            if (t.getEstado().equals("Pendiente")) pendientes.add(t);
        }
        return pendientes;
    }

    public static ArrayList<Tarea> obtenerCompletadas() {
        ArrayList<Tarea> completadas = new ArrayList<>();
        for (Tarea t : Almacen.getTareas()) {
            if (t.getEstado().equals("Completada")) completadas.add(t);
        }
        return completadas;
    }

    public static ArrayList<Tarea> buscar(String texto) {
        ArrayList<Tarea> resultado = new ArrayList<>();
        for (Tarea t : Almacen.getTareas()) {
            if (t.getTitulo().toLowerCase().contains(texto.toLowerCase()) ||
                t.getDescripcion().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(t);
            }
        }
        return resultado;
    }

    public static void editarTarea(int id, String titulo, String descripcion,
                                    String prioridad, String estado) {
        Tarea t = Almacen.buscarTareaPorId(id);
        if (t != null) {
            t.setTitulo(titulo);
            t.setDescripcion(descripcion);
            t.setPrioridad(prioridad);
            t.setEstado(estado);
        }
    }

    public static void eliminarTarea(int id) {
        Almacen.eliminarTarea(id);
    }
}
