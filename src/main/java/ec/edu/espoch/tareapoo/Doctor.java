/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.tareapoo;

/**
 *
 * @author USUARIO
 */
public class Doctor {
    
    public int idDoctor;
    public String nombre;
    public String especialidad;
    public boolean disponible;

    public void asignarTratamiento(String paciente, String tratamiento) {
        System.out.println("Se asigno tratamiento a " + paciente);
    }

    public void solicitarPrueba(String paciente, String tipo) {
        System.out.println("Se pidió una prueba para " + paciente);
    }

    public void revisarResultado(String prueba) {
        System.out.println("Revisando resultado de la prueba");
    }

    public void actualizarDiagnostico(String paciente, String diagnostico) {
        System.out.println("Se actualizó el diagnóstico de " + paciente);
    }

    public boolean estaDisponible() {
        System.out.println("Revisando si el doctor está disponible");
        return disponible;
    }
}