public class Main {
    public static void main(String[] args) {
        Pila pila = new Pila();
        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.push(40);
        pila.push(50);

        System.out.println("Elemento en la cima: " + pila.peek()); // Muestra el que esta en la cima de la pila 
        System.out.println(pila.pop());
        System.out.println(pila.pop());
        System.out.println(pila.pop());
        System.out.println(pila.pop());       
        System.out.println("Elemento en la cima después de varios pop: " + pila.peek()); // Muestra el que esta en la cima de la pila después de varios pop
        
        
    }
}