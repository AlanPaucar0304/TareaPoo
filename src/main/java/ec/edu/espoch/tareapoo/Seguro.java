/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.tareapoo;

/**
 *
 * @author USUARIO
 */
public class Seguro {
    
    public int idSeguro;
    public String numeroPoliza;
    public boolean activo;
    public String cobertura;
    public String fechaVencimiento;

    public void verificarEstado() {
        System.out.println("Revisando estado del seguro");
    }

    public boolean estaActivo() {
        System.out.println("Consultando seguro");
        return activo;
    }
}