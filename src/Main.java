import expresionesAritmeticas.Pila;

import java.util.Scanner;

import static expresionesAritmeticas.AnalizadorExpresiones.evaluarExpresion;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        // Pila de demostración manual (usando Character con ArrayList)
        Pila<Character> pilaDemo = new Pila<>();

        do {
            System.out.println("\n╔══════════════════════════════════╗");
            System.out.println("║ MENÚ PRINCIPAL - PILAS DINÁMICAS ║");
            System.out.println("╚══════════════════════════════════╝");
            System.out.println("1. Evaluar expresión aritmética (con dos pilas)");
            System.out.println("2. Demostración manual de la Pila (push/pop/peek)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            String entradaOpcion = scanner.nextLine();
            try {
                opcion = Integer.parseInt(entradaOpcion.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número.");
                opcion = -1; // valor inválido para repetir
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la expresión (ej: (3+5)*2-4/2 o 12+3*4): ");
                    String expr = scanner.nextLine();
                    try {
                        double resultado = evaluarExpresion(expr);
                        System.out.println(" -> El resultado de la expresión es: " + resultado);
                    } catch (Exception e) {
                        System.err.println("ERROR: " + e.getMessage());
                    }
                    break;

                case 2:
                    int subOpcion;
                    do {
                        System.out.println("\n  ─── Submenú de la Pila ───");
                        System.out.println("  1. Push (Apilar carácter)");
                        System.out.println("  2. Pop  (Desapilar)");
                        System.out.println("  3. Peek (Ver tope sin eliminar)");
                        System.out.println("  4. Mostrar contenido de la pila");
                        System.out.println("  5. Vaciar pila");
                        System.out.println("  0. Volver al menú principal");
                        System.out.print("  Opción: ");
                        subOpcion = scanner.nextInt();
                        scanner.nextLine();

                        switch (subOpcion) {
                            case 1:
                                System.out.print("Ingrese un carácter para apilar: ");
                                String entrada = scanner.nextLine();
                                if (!entrada.isEmpty()) {
                                    char caracter = entrada.charAt(0);
                                    pilaDemo.push(caracter);
                                    System.out.println("Apilado: '" + caracter + "'");
                                } else {
                                    System.out.println("Entrada vacía.");
                                }
                                break;
                            case 2:
                                try {
                                    char removido = pilaDemo.pop();
                                    System.out.println("Desapilado: '" + removido + "'");
                                } catch (RuntimeException e) {
                                    System.err.println("ERROR: " + e.getMessage());
                                }
                                break;
                            case 3:
                                try {
                                    char tope = pilaDemo.peek();
                                    System.out.println("Tope actual: '" + tope + "'");
                                } catch (RuntimeException e) {
                                    System.err.println("ERROR: " + e.getMessage());
                                }
                                break;
                            case 4:
                                System.out.print("Contenido: ");
                                pilaDemo.mostrar();
                                break;
                            case 5:
                                pilaDemo.limpiar();
                                System.out.println("Pila vaciada correctamente.");
                                break;
                            case 0:
                                System.out.println("Volviendo...");
                                break;
                            default:
                                System.out.println("Opción inválida.");
                        }
                    } while (subOpcion != 0);
                    break;

                case 0:
                    System.out.println("¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}