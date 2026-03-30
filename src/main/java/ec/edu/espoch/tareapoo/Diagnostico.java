/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.tareapoo;

/**
 *
 * @author USUARIO
 */
public class Diagnostico {
    
    public int idDiagnostico;
    public String descripcion;
    public String fecha;
    public int idDoctor;
    public boolean registrado;

    public void registrar(String descripcion, String doctor) {
    }

    public boolean estaRegistrado() {
        return registrado;
    }

    public void actualizar(String descripcion) {
    }
}