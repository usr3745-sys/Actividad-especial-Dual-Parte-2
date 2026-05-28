package net.salesianos.investigadores;

import java.util.Arrays;

public class Matematico extends Investigador {
    private int[][] resultadosActuales;

    public Matematico(String nombre, double sueldo) {
        super(nombre, "Matemáticas", sueldo);
        this.resultadosActuales = new int[][]{
            {1, 2, 3},
            {4, 5, 6}
        };
    }

    @Override
    public String estadoSueldo() {
        if (this.getSueldo() < 1800) {
            return "AVISO: Solicito urgentemente un aumento de sueldo.";
        } else {
            return "El sueldo es correcto.";
        }
    }

    @Override
    public void trabajar(Object parametro) {
        if (parametro instanceof Integer) {
            int escalar = (Integer) parametro;
            for (int i = 0; i < resultadosActuales.length; i++) {
                for (int j = 0; j < resultadosActuales[i].length; j++) {
                    resultadosActuales[i][j] *= escalar;
                }
            }
            System.out.println("Matriz multiplicada por " + escalar + ". Nuevo estado:");
            mostrarMatriz();
        } 
        else if (parametro instanceof int[][]) {
            int[][] matrizRecibida = (int[][]) parametro;
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 3; j++) {
                    resultadosActuales[i][j] += matrizRecibida[i][j];
                }
            }
            System.out.println("Matriz sumada. Nuevo estado:");
            mostrarMatriz();
        }
    }

    private void mostrarMatriz() {
        for (int[] fila : resultadosActuales) {
            System.out.println(Arrays.toString(fila));
        }
    }
}