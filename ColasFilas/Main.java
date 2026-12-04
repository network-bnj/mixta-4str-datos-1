
public class Main {

    public static void main(String[] args) {

        Cola cola = new Cola();

        cola.enqueue(101);
        cola.enqueue(102);
        cola.enqueue(103);

        System.out.println("Turno atendido: " + cola.dequeue());

        cola.enqueue(104);

        System.out.println("Siguiente turno: " + cola.peek());
    }
}
