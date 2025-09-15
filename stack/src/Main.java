import java.util.Stack;

class Accion {
    int id;
    String action;

    Accion(int id, String action) {
        this.id = id;
        this.action = action;
    }
}

public class Main {
    public static void main(String[] args) {
        Stack<Accion> pila = new Stack<>();

        pila.push(new Accion(1, "Escribir titulo"));
        pila.push(new Accion(2, "Escribir parrafo"));
        pila.push(new Accion(3, "Borrar parrafo"));

        System.out.println("Acciones en la pila:");
        for (Accion a : pila) {
            System.out.println(a.id + " . " + a.action);
        }

        // Quita la última acción de la pila
        Accion deshecha = pila.pop();
        System.out.println("\nSe deshizo: " + deshecha.id + " - " + deshecha.action);

        // Mostrar qué acción se desharía si vuelves a hacerlo
        Accion siguiente = pila.peek();
        System.out.println("La siguiente a deshacer sería: " + siguiente.id + " - " + siguiente.action);

        // Mostrar acciones restantes
        System.out.println("\nAcciones restantes:");
        for (Accion a : pila) {
            System.out.println(a.id + "." + a.action);
        }
    }
}