/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.tareapoo;

/**
 *
 * @author USUARIO
 */
public class Receta {
    
    public int idReceta;
    public int idDoctor;
    public int idPaciente;
    public String medicamento;
    public String fecha;
    public boolean valida;

    public void emitir(String doctor, String medicamento) {
        System.out.println("Receta emitida");
    }

    public boolean esValida() {
        System.out.println("Verificando receta");
        return valida;
    }

    public void invalidar() {
        System.out.println("Receta invalidada");
    }
}