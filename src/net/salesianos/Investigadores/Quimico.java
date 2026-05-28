package net.salesianos.investigadores;

import net.salesianos.TrabajoDual;
import java.util.ArrayList;

public class Quimico extends Investigador implements TrabajoDual {
    private ArrayList<String> elementosReaccion;

    public Quimico(String nombre, double sueldo) {
        super(nombre, "Química", sueldo);
        this.elementosReaccion = new ArrayList<>();
    }

    public void añadirElemento(String elemento) {
        this.elementosReaccion.add(elemento);
        System.out.println("Elemento añadido: " + elemento);
    }

    @Override
    public String estadoSueldo() {
        if (this.getSueldo() < 1200) {
            return "AVISO: Solicito un aumento de sueldo.";
        } else {
            return "El sueldo es correcto.";
        }
    }

    @Override
    public void trabajar(Object parametro) {
        if (elementosReaccion.isEmpty()) {
            System.out.println("No hay elementos.");
            return;
        }
        int izquierda = 0;
        int derecha = elementosReaccion.size() - 1;
        while (izquierda < derecha) {
            String temp = elementosReaccion.get(izquierda);
            elementosReaccion.set(izquierda, elementosReaccion.get(derecha));
            elementosReaccion.set(derecha, temp);
            izquierda++;
            derecha--;
        }
        System.out.println("Elementos mezclados: " + elementosReaccion);
    }

    @Override
    public void realizarTrabajoDual() {
        System.out.println("Químico haciendo trabajo dual: Ordenando y eliminando el mayor...");
        if (elementosReaccion.isEmpty()) return;

        for (int i = 0; i < elementosReaccion.size() - 1; i++) {
            for (int j = 0; j < elementosReaccion.size() - i - 1; j++) {
                if (elementosReaccion.get(j).length() > elementosReaccion.get(j+1).length()) {
                    String temp = elementosReaccion.get(j);
                    elementosReaccion.set(j, elementosReaccion.get(j+1));
                    elementosReaccion.set(j+1, temp);
                }
            }
        }
        String eliminado = elementosReaccion.remove(elementosReaccion.size() - 1);
        System.out.println("Fórmula ordenada. Se eliminó el más largo: " + eliminado);
        System.out.println("Lista actual: " + elementosReaccion);
    }
}