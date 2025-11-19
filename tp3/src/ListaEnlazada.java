import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class ListaEnlazada<T> implements Iterable<T> {
    private Nodo<T> primero;
    private Nodo<T> ultimo;

    public ListaEnlazada() {
        this.primero = null;
        this.ultimo = null;
    }

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (primero == null) {
            primero = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
            ultimo = nuevo;
        }
    }

    public void agregarAlInicio(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.setSiguiente(primero);
        primero = nuevo;
        if (ultimo == null) ultimo = nuevo;
    }

    public void agregarEnIndice(int indice, T dato) {
        if (indice <= 0) {
            agregarAlInicio(dato);
            return;
        }
        Nodo<T> actual = primero;
        int i = 0;
        while (actual != null && i < indice - 1) {
            actual = actual.getSiguiente();
            i++;
        }
        Nodo<T> nuevo = new Nodo<>(dato);
        if (actual == null) {
            // agregar al final
            if (ultimo == null) {
                primero = nuevo;
                ultimo = nuevo;
            } else {
                ultimo.setSiguiente(nuevo);
                ultimo = nuevo;
            }
        } else {
            nuevo.setSiguiente(actual.getSiguiente());
            actual.setSiguiente(nuevo);
            if (actual == ultimo) ultimo = nuevo;
        }
    }

    public void agregarOrdenado(T dato, Comparator<T> cmp) {
        if (primero == null) {
            agregar(dato);
            return;
        }
        if (cmp.compare(dato, primero.getDato()) <= 0) {
            agregarAlInicio(dato);
            return;
        }
        Nodo<T> actual = primero;
        while (actual.getSiguiente() != null && cmp.compare(dato, actual.getSiguiente().getDato()) > 0) {
            actual = actual.getSiguiente();
        }
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.setSiguiente(actual.getSiguiente());
        actual.setSiguiente(nuevo);
        if (nuevo.getSiguiente() == null) ultimo = nuevo;
    }


    public boolean eliminar(T dato) {
        Nodo<T> actual = primero;
        Nodo<T> anterior = null;
        while (actual != null) {
            if ((dato == null && actual.getDato() == null) || (dato != null && dato.equals(actual.getDato()))) {
                if (anterior == null) {
                    primero = actual.getSiguiente();
                    if (primero == null) ultimo = null;
                } else {
                    anterior.setSiguiente(actual.getSiguiente());
                    if (anterior.getSiguiente() == null) ultimo = anterior;
                }
                return true;
            }
            anterior = actual;
            actual = actual.getSiguiente();
        }
        return false;
    }

    public boolean contains(T dato) {
        Nodo<T> actual = primero;
        while (actual != null) {
            if ((dato == null && actual.getDato() == null) || (dato != null && dato.equals(actual.getDato()))) return true;
            actual = actual.getSiguiente();
        }
        return false;
    }

    public int size() {
        int c = 0;
        Nodo<T> actual = primero;
        while (actual != null) {
            c++;
            actual = actual.getSiguiente();
        }
        return c;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Nodo<T> actual = primero;
        while (actual != null) {
            sb.append(actual.getDato());
            if (actual.getSiguiente() != null) sb.append(" -> ");
            actual = actual.getSiguiente();
        }
        return sb.toString();
    }

    public Nodo<T> getPrimero() {
        return primero;
    }

    public T eliminarPrimero() {
        if (primero == null) return null;
        T dato = primero.getDato();
        primero = primero.getSiguiente();
        if (primero == null) ultimo = null;
        return dato;
    }

    public T eliminarUltimo() {
        if (primero == null) return null;
        if (primero == ultimo) {
            T dato = primero.getDato();
            primero = null;
            ultimo = null;
            return dato;
        }
        Nodo<T> actual = primero;
        while (actual.getSiguiente() != ultimo) {
            actual = actual.getSiguiente();
        }
        T dato = ultimo.getDato();
        actual.setSiguiente(null);
        ultimo = actual;
        return dato;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> current = primero;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T dato = current.getDato();
                current = current.getSiguiente();
                return dato;
            }
        };
    }
}
