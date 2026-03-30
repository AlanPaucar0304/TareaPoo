/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.tareapoo;

/**
 *
 * @author USUARIO
 */
public class PruebaLaboratorio {
    
  public int idPrueba;
    public String tipo;
    public int idPaciente;
    public boolean muestraRecolectada;
    public String resultado;
    public boolean completada;

    public void procesar(String equipo) {
        System.out.println("Procesando prueba");
    }

    public void subirResultado(String resultado) {
        System.out.println("Resultado guardado");
    }

    public void verificarMuestra() {
        System.out.println("Revisando muestra");
    }

    public boolean estaCompleta() {
        System.out.println("Revisando si está completa");
        return completada;
    }
}