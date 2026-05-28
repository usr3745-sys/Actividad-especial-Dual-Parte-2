package net.salesianos.investigadores;

import net.salesianos.TrabajoDual;
import java.util.ArrayList;

public class Biologo extends Investigador implements TrabajoDual {
    private ArrayList<String> especimenesInvestigacion;

    public Biologo(String nombre, double sueldo) {
        super(nombre, "Biología", sueldo);
        this.especimenesInvestigacion = new ArrayList<>();
    }

    public void añadirEspecimen(String especimen) {
        this.especimenesInvestigacion.add(especimen);
        System.out.println("Espécimen añadido: " + especimen);
    }

    @Override
    public String estadoSueldo() {
        if (this.getSueldo() < 1500) {
            return "AVISO: Solicito un aumento de sueldo.";
        } else {
            return "El sueldo es correcto.";
        }
    }

    @Override
    public void trabajar(Object parametro) {
        if (especimenesInvestigacion.isEmpty()) {
            System.out.println("La lista está vacía.");
            return;
        }

        for (int i = 0; i < especimenesInvestigacion.size() - 1; i++) {
            for (int j = 0; j < especimenesInvestigacion.size() - i - 1; j++) {
                if (especimenesInvestigacion.get(j).length() > especimenesInvestigacion.get(j+1).length()) {
                    String temp = especimenesInvestigacion.get(j);
                    especimenesInvestigacion.set(j, especimenesInvestigacion.get(j+1));
                    especimenesInvestigacion.set(j+1, temp);
                }
            }
        }

        String eliminado = especimenesInvestigacion.remove(especimenesInvestigacion.size() - 1);
        System.out.println("Lista ordenada. Se eliminó el mayor: " + eliminado);
        System.out.println("Lista actual: " + especimenesInvestigacion);
    }

    @Override
    public void realizarTrabajoDual() {
        System.out.println("Biólogo haciendo trabajo dual: Invirtiendo lista...");
        ArrayList<String> invertida = new ArrayList<>();
        for (int i = especimenesInvestigacion.size() - 1; i >= 0; i--) {
            invertida.add(invertida.size(), especimenesInvestigacion.get(i));
        }
        this.especimenesInvestigacion = invertida;
        System.out.println("Lista invertida: " + especimenesInvestigacion);
    }
}