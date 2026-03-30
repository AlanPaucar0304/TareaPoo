/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.tareapoo;

/**
 *
 * @author USUARIO
 */
public class TareaPoo {

    public static void main(String[] args) {

Administrador admin = new Administrador();
        Paciente p = new Paciente();
        Doctor d = new Doctor();
        Cita c = new Cita();
        Seguro s = new Seguro();
        Medicamento m = new Medicamento();

        p.registrar("Juan", "2026");

        d.asignarTratamiento("Juan", "Paracetamol");

        c.crear("Juan", "Doctor", "2026");
        c.confirmar("Seguro");

        s.estaActivo();

        m.verificarStock();

        admin.generarReporte("2026");

        System.out.println("Fin del programa");
    }
}