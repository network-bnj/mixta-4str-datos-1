
public class PilaString {

    String[] datos = new String[10];
    int tope = -1;

    public void push(String pagina) {
        tope++;
        datos[tope] = pagina;
    }

    public String pop() {
        String pagina = datos[tope];
        tope--;
        return pagina;
    }

    public String peek() {
        return datos[tope];
    }
}
