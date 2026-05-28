package net.salesianos.investigadores;

public abstract class Investigador {
    private String nombre;
    private String especialidad;
    private double sueldo;

    public Investigador(String nombre, String especialidad, double sueldo) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.sueldo = sueldo;
    }

    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public double getSueldo() { return sueldo; }
    public void setSueldo(double sueldo) { this.sueldo = sueldo; }

    public void identificacion() {
        System.out.println("--- Datos del Investigador ---");
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Especialidad: " + this.especialidad);
        System.out.println("Sueldo: " + this.sueldo + "€");
    }

    public void hacerCalculoBasico(double n1, double n2) {
        System.out.println("Cálculo básico:");
        System.out.println("Suma: " + n1 + " + " + n2 + " = " + (n1 + n2));
        System.out.println("Resta: " + n1 + " - " + n2 + " = " + (n1 - n2));
    }

    public abstract String estadoSueldo();
    public abstract void trabajar(Object parametro);
}