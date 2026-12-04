public class MainD {

    public static void main(String[] args) {

        Cola impresora = new Cola();

        impresora.enqueue(11);
        impresora.enqueue(12);
        impresora.enqueue(13);

        System.out.println("Imprimiendo: " + impresora.dequeue());
        System.out.println("Imprimiendo: " + impresora.dequeue());

        System.out.println("Siguiente documento: " + impresora.peek());
    }
}