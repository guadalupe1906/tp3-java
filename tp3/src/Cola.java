public class Cola<T> {
    private ListaEnlazada<T> lista;

    public Cola() {
        this.lista = new ListaEnlazada<>();
    }

    public void insertar(T dato) {
        lista.agregar(dato);
    }

    public T quitar() {
        return lista.eliminarPrimero();
    }

    public T verPrimero() {
        Nodo<T> n = lista.getPrimero();
        return (n == null) ? null : n.getDato();
    }

    public boolean estaVacia() {
        return lista.estaVacia();
    }

    public int size() {
        return lista.size();
    }

    // Metodo recursivo: contar elementos en la cola
    public int sizeRecursivo() {
        return sizeRecursivoNodo(lista.getPrimero());
    }

    private int sizeRecursivoNodo(Nodo<T> nodo) {
        if (nodo == null) return 0;
        return 1 + sizeRecursivoNodo(nodo.getSiguiente());
    }

    // Metodo recursivo: invertir la cola
    public void invertirRecursivo() {
        if (estaVacia()) return;
        T front = quitar();
        invertirRecursivo();
        insertar(front);
    }

    // Metodo recursivo: imprimir elementos en orden
    public void imprimirRecursivo() {
        imprimirDesdeNodo(lista.getPrimero());
    }

    private void imprimirDesdeNodo(Nodo<T> nodo) {
        if (nodo == null) return;
        System.out.println(nodo.getDato());
        imprimirDesdeNodo(nodo.getSiguiente());
    }
}
