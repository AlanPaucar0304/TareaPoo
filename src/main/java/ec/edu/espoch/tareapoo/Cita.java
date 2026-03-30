/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.tareapoo;

/**
 *
 * @author USUARIO
 */
public class Cita {
    
    public int idCita;
    public int idPaciente;
    public int idDoctor;
    public String fecha;
    public String hora;
    public String estado;

    public void crear(String paciente, String doctor, String fecha) {
        System.out.println("Cita creada");
    }

    public void confirmar(String seguro) {
        System.out.println("Cita confirmada");
    }

    public void cancelar() {
        System.out.println("Cita cancelada");
    }
}