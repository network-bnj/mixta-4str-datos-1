
public class Main {

    public static void main(String[] args) {

        PilaChar pila = new PilaChar();

        // Introducir las letras
        pila.push('J');
        pila.push('A');
        pila.push('V');
        pila.push('A');

        // Extraer las letras
        System.out.print(pila.pop());
        System.out.print(pila.pop());
        System.out.print(pila.pop());
        System.out.print(pila.pop());

    }
}
