package expresionesAritmeticas;

import java.util.Scanner;

public class AnalizadorExpresiones {

    // Evalúa la expresión usando pilas dinámicas
    public static double evaluarExpresion(String expresion) {
        // Eliminar espacios en blanco
        expresion = expresion.replaceAll("\\s+", "");
        System.out.println("\n=== EVALUANDO: " + expresion + " ===");

        // Pila de operandos (números) -> usa Double para guardar 8, 16, 2, etc.
        Pila<Double> operandos = new Pila<>();
        // Pila de operadores (símbolos) -> usa Character
        Pila<Character> operadores = new Pila<>();

        int i = 0;
        while (i < expresion.length()) {
            char c = expresion.charAt(i);

            // Mostrar estado actual (tal como en tu tabla)
            System.out.println("\n-> Token leído: '" + c + "'");
            System.out.print("  Pila Operandos: ");
            operandos.mostrar();
            System.out.print("  Pila Operadores: ");
            operadores.mostrar();

            // 1. Si es dígito, leer el número completo (ej: 12, 345)
            if (Character.isDigit(c)) {
                StringBuilder numero = new StringBuilder();
                while (i < expresion.length() && Character.isDigit(expresion.charAt(i))) {
                    numero.append(expresion.charAt(i));
                    i++;
                }
                double valor = Double.parseDouble(numero.toString());
                operandos.push(valor);
                System.out.println("  -> Apilar operando: " + valor);
                continue; // ya avanzamos i dentro del while
            }

            // 2. Si es paréntesis de apertura
            else if (c == '(') {
                operadores.push(c);
                System.out.println("  -> Apilar '('");
            }

            // 3. Si es paréntesis de cierre, resolver hasta encontrar '('
            else if (c == ')') {
                System.out.println("  -> Cerrando paréntesis, resolviendo operaciones internas...");
                while (!operadores.estaVacia() && operadores.peek() != '(') {
                    aplicarOperador(operandos, operadores);
                }
                if (!operadores.estaVacia() && operadores.peek() == '(') {
                    operadores.pop(); // descartar '('
                    System.out.println("  ➔ Descartar '('");
                } else {
                    throw new RuntimeException("Error: Paréntesis no balanceados");
                }
            }

            // 4. Si es operador (+, -, *, /)
            else if (esOperador(c)) {
                // Mientras haya operador en tope con mayor o igual prioridad, resolverlo primero
                while (!operadores.estaVacia() && prioridad(operadores.peek()) >= prioridad(c)) {
                    aplicarOperador(operandos, operadores);
                }
                operadores.push(c);
                System.out.println("  ➔ Apilar operador: " + c);
            }

            // 5. Carácter inválido
            else {
                throw new RuntimeException("Carácter no válido: " + c);
            }

            i++; // avanzar al siguiente token
        }

        // Al terminar la expresión, resolver todos los operadores pendientes
        System.out.println("\n=== Resolviendo operadores pendientes ===");
        while (!operadores.estaVacia()) {
            aplicarOperador(operandos, operadores);
        }

        // El resultado final debe ser el único elemento en la pila de operandos
        if (operandos.mostrarLongitud() != 1) {
            throw new RuntimeException("Error en la evaluación: la pila de operandos tiene " + operandos.mostrarLongitud() + " elementos.");
        }

        double resultadoFinal = operandos.pop();
        System.out.println("\n=== RESULTADO FINAL: " + resultadoFinal + " ===");
        return resultadoFinal;
    }

    /**
     * Aplica el operador del tope de la pila de operadores a los dos operandos del tope.
     * Este método es el corazón del algoritmo LIFO.
     */
    private static void aplicarOperador(Pila<Double> operandos, Pila<Character> operadores) {
        char operador = operadores.pop();
        System.out.println("  -> Desapilar operador: " + operador);

        double op2 = operandos.pop();
        double op1 = operandos.pop();
        double resultado = 0;

        switch (operador) {
            case '+': resultado = op1 + op2; break;
            case '-': resultado = op1 - op2; break;
            case '*': resultado = op1 * op2; break;
            case '/':
                if (op2 == 0) throw new RuntimeException("División por cero");
                resultado = op1 / op2;
                break;
            default: throw new RuntimeException("Operador desconocido: " + operador);
        }

        operandos.push(resultado);
        System.out.println("    -> " + op1 + " " + operador + " " + op2 + " = " + resultado + " -> Apilar resultado: " + resultado);
        System.out.print("    Estado actual - Operandos: ");
        operandos.mostrar();
        System.out.print("    Estado actual - Operadores: ");
        operadores.mostrar();
    }

    // Verifica si un carácter es operador válido
    private static boolean esOperador(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    // Retorna la prioridad (precedencia) de los operadores
    private static int prioridad(char op) {
        switch (op) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            default: return 0;
        }
    }
}
