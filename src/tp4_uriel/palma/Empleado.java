/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp4_uriel.palma;


public class Empleado {
    
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    private static int totalEmpleados = 0;
    private static int idAsignado = 0;

    
    public Empleado(int id, String nombre, String puesto, double salario) {
    this.id = id;
    this.nombre = nombre;
    this.puesto = puesto;
    this.salario = salario;
    totalEmpleados++;
    if (id > idAsignado){
        idAsignado = id;
    }
    }
    
    public Empleado(String nombre, String puesto){
        this.id = ++idAsignado;
        this.nombre = nombre;
        this.puesto = puesto;
        salario = 750000;
        totalEmpleados++;
    }
    
    public void actualizarSalario(int porcentajeAumento){
        salario = salario + (salario * (porcentajeAumento / 100.0));
    }
    public void actualizarSalario(double cantidadAumento){
        salario = salario + cantidadAumento;
    }
    
    @Override
    public String toString(){
        return "Empleado{id=" + id + ", nombre='" + nombre + '\'' +
               ", puesto='" + puesto + '\'' + ", salario=" + salario + '}';
    }
    
    public static int mostrarTotalEmpleados(){
        return totalEmpleados;
    }
    
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public double getSalario() {
        return salario;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
    
}

