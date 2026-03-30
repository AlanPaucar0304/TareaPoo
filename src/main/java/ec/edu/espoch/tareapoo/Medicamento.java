/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.tareapoo;

/**
 *
 * @author USUARIO
 */
public class Medicamento {
    
    public int idMedicamento;
    public String nombre;
    public int cantidad;
    public boolean enStock;

    public void verificarStock() {
        System.out.println("Revisando stock");
    }

    public void actualizarCantidad(int cantidad) {
        System.out.println("Cantidad actualizada");
    }

    public boolean estaEnStock() {
         System.out.println("Consultando si hay stock");
         return enStock;

    }
}
