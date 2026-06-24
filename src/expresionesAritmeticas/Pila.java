package expresionesAritmeticas;

import java.util.ArrayList;

public class Pila<T> {
    private ArrayList<T> numeros;

    public boolean estaVacia(){
        return numeros.isEmpty();
    }

    public Pila() {
        numeros = new ArrayList<>();
    }

    public void push(T dato) {
        numeros.addLast(dato);
    }

    public T pop() {
        if(estaVacia()){
            System.out.println("No hay datos por eliminar en la pila.\n");
            return null;
        }
        return numeros.removeLast();
    }

    // Ver tope (peek) - sin remover
    public T peek() {
        if(estaVacia()){
            System.out.println("La pila no tiene datos.\n");
            return null;
        }
        return numeros.getLast();
    }

    public int mostrarLongitud(){
        return numeros.size();
    }

    public void limpiar() {
        numeros.clear();
    }

    // Muestra el contenido en formato [fondo, ..., tope]
    public void mostrar() {
        if (estaVacia()) {
            System.out.println("[ ]");
            return;
        }
        System.out.print("[ ");
        for (int i = 0; i < numeros.size(); i++) {
            System.out.print(numeros.get(i));
            if (i < numeros.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]  ← (Tope a la derecha)");
    }
}
