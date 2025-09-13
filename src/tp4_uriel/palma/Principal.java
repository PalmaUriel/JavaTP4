/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp4_uriel.palma;

/**
 *
 * @author Uriss
 */
public class Principal {

    public static void main(String[] args) {
        Empleado nuevo1 = new Empleado(10, "Gustavo", "Soporte", 950000);
        Empleado nuevo2 = new Empleado("Jose", "Ingeniero");
        Empleado nuevo3 = new Empleado(14, "Esteban", "CiberSeguridad", 1200000);
        Empleado nuevo4 = new Empleado("Sofia", "Frontend");
        
        nuevo1.actualizarSalario(15);
        nuevo2.actualizarSalario(540000.0);
        nuevo3.actualizarSalario(300000.0);
        nuevo4.actualizarSalario(25);
        
        System.out.println(nuevo1);
        System.out.println(nuevo2);
        System.out.println(nuevo3);
        System.out.println(nuevo4);
        
        System.out.println("El total de empleados en la empresa es: " + Empleado.mostrarTotalEmpleados());
        
    }
    
}
