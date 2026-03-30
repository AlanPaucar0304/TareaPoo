/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.tareapoo;

/**
 *
 * @author USUARIO
 */
public class Paciente {
    
    public String nombre;
    public int idPaciente;
    public String fechaNacimiento;
    public String estadoSalud;
    public boolean tieneSeguro;

    public void registrar(String nombre, String fecha) {
        System.out.println("Paciente registrado: " + nombre);
    }

    public void obtenerHistorial() {
        System.out.println("Mostrando historial del paciente");
    }

    public void actualizarEstado(String estado) {
        System.out.println("Estado actualizado a " + estado);
    }

    public boolean tieneAlergia(String medicamento) {
         System.out.println("Revisando alergia");
    return false;
    }
}