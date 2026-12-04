public class Pila {

    int[] datos = new int[10];

    int tope = -1;
  
public void push(int numero) {
    tope++;
        datos[tope] = numero;
}

public int pop() {
    int numero = datos[tope];
       tope--;
    return numero;
}

public int peek() {
    return datos[tope];
    }
}