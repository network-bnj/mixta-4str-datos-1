
public class Cola {

    int[] datos = new int[10];
    int inicio = 0;
    int fin = -1;

    public void enqueue(int turno) {
        fin++;
        datos[fin] = turno;
    }

    public int dequeue() {
        int turno = datos[inicio];
        inicio++;
        return turno;
    }

    public int peek() {
        return datos[inicio];
    }
}
