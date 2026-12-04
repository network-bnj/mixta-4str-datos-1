
public class PilaChar {

    char[] datos = new char[10];

    int tope = -1;

    // Agregar una letra
    public void push(char letra) {
        tope++;
        datos[tope] = letra;
    }

    // Sacar una letra
    public char pop() {
        char letra = datos[tope];
        tope--;
        return letra;
    }

    // Consultar la letra superior
    public char peek() {
        return datos[tope];
    }
}
