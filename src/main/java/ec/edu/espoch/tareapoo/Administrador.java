/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.tareapoo;

/**
 *
 * @author USUARIO
 */
public class Administrador {
    
public int idAdministrador;
    public String nombre;

    public void generarReporte(String fecha) {
        System.out.println("Generando reporte del dia " + fecha);
    }

    public void verificarTransacciones(String fecha) {
        System.out.println("Revisando transacciones de " + fecha);
    }
}