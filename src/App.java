import java.util.Scanner;
// Importamos todo lo que está dentro de las carpetas de net
import net.salesianos.TrabajoDual;
import net.salesianos.investigadores.*;

public class App {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        Investigador mate = new Matematico("Ernesto", 1750);
        Biologo bio = new Biologo("Ana", 1600);
        Quimico quim = new Quimico("Carlos", 1150);

        boolean salirPrincipal = false;

        while (!salirPrincipal) {
            System.out.println("\n=== SELECCIÓN DE INVESTIGADOR ===");
            System.out.println("1. Matemático (Ernesto)");
            System.out.println("2. Biólogo (Ana)");
            System.out.println("3. Químico (Carlos)");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opción: ");
            
            String opcionStr = teclado.nextLine();
            int opcion = 0;

            try {
                opcion = Integer.parseInt(opcionStr);
            } catch (NumberFormatException e) {
                System.out.println("ERROR: ¡Debes introducir un número válido!");
                continue; 
            } finally {
                System.out.println("[Sistema] Procesando opción ingresada...");
            }

            switch (opcion) {
                case 1:
                    menuMatematico(teclado, mate);
                    break;
                case 2:
                    menuBiologo(teclado, bio);
                    break;
                case 3:
                    menuQuimico(teclado, quim);
                    break;
                case 4:
                    salirPrincipal = true;
                    System.out.println("Saliendo del programa.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
        teclado.close();
    }

    private static void menuMatematico(Scanner teclado, Investigador m) {
        System.out.println("\n--- MENÚ MATEMÁTICO ---");
        m.identificacion();
        System.out.println("Estado Sueldo: " + m.estadoSueldo());
        m.hacerCalculoBasico(10, 5);
        System.out.println("Ejecutando simulación de Trabajo:");
        m.trabajar(2);
    }

    private static void menuBiologo(Scanner teclado, Biologo b) {
        System.out.println("\n--- MENÚ BIÓLOGO ---");
        b.identificacion();
        System.out.println("Estado Sueldo: " + b.estadoSueldo());
        
        System.out.print("Introduce un espécimen: ");
        String esp = teclado.nextLine();
        b.añadirEspecimen(esp);
        b.añadirEspecimen("Bacteria"); 
        
        System.out.println("1. Trabajar normal | 2. Trabajo Dual");
        String op = teclado.nextLine();
        if (op.equals("1")) {
            b.trabajar(null);
        } else {
            b.realizarTrabajoDual();
        }
    }

    private static void menuQuimico(Scanner teclado, Quimico q) {
        System.out.println("\n--- MENÚ QUÍMICO ---");
        q.identificacion();
        System.out.println("Estado Sueldo: " + q.estadoSueldo());
        
        System.out.print("Introduce un elemento: ");
        String elem = teclado.nextLine();
        q.añadirElemento(elem);
        q.añadirElemento("Oxígeno"); 
        
        System.out.println("1. Trabajar normal | 2. Trabajo Dual");
        String op = teclado.nextLine();
        if (op.equals("1")) {
            q.trabajar(null);
        } else {
            q.realizarTrabajoDual();
        }
    }
}