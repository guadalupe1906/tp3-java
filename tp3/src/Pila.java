public class Pila<T> {
    private ListaEnlazada<T> lista;

    public Pila() {
        this.lista = new ListaEnlazada<>();
    }

    public void push(T dato) {
        lista.agregarAlInicio(dato);
    }

    public T pop() {
        return lista.eliminarPrimero();
    }

    public T peek() {
        Nodo<T> n = lista.getPrimero();
        return (n == null) ? null : n.getDato();
    }

    public boolean estaVacia() {
        return lista.estaVacia();
    }

    public int size() {
        return lista.size();
    }

    // Metodo recursivo: contar elementos recursivamente
    public int sizeRecursivo() {
        return sizeRecursivoNodo(lista.getPrimero());
    }

    private int sizeRecursivoNodo(Nodo<T> nodo) {
        if (nodo == null) return 0;
        return 1 + sizeRecursivoNodo(nodo.getSiguiente());
    }

    // Metodo recursivo: imprimir la pila desde cima hacia abajo
    public void imprimirRecursivo() {
        imprimirDesdeNodo(lista.getPrimero());
    }

    private void imprimirDesdeNodo(Nodo<T> nodo) {
        if (nodo == null) return;
        System.out.println(nodo.getDato());
        imprimirDesdeNodo(nodo.getSiguiente());
    }

    // Metodo recursivo: invertir la pila (usa operaciones pop/push)
    public void invertirRecursivo() {
        if (estaVacia()) return;
        T top = pop();
        invertirRecursivo();
        insertarEnFondo(top);
    }

    private void insertarEnFondo(T dato) {
        if (estaVacia()) {
            push(dato);
            return;
        }
        T top = pop();
        insertarEnFondo(dato);
        push(top);
    }
}
