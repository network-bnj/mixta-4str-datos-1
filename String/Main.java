
public class Main {

    public static void main(String[] args) {

        PilaString pila = new PilaString();

        pila.push("Inicio");
        pila.push("Google");
        pila.push("YouTube");

        System.out.println("Sale: " + pila.pop());
        System.out.println("Página actual: " + pila.peek());

        System.out.println("Sale: " + pila.pop());
        System.out.println("Página actual: " + pila.peek());
    }
}
