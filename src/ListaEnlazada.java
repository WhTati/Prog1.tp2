import java.util.Comparator;

public class ListaEnlazada<T> {
    private Nodo<T> cabeza;
    private int tamaño;

    public ListaEnlazada() {
        this.cabeza = null; 
        this.tamaño = 0;
    }

    public Nodo<T> getCabeza() { return cabeza; }
    public int getTamaño() { return tamaño; }

    public boolean esVacia() { 
        return cabeza == null; 
    }

    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamaño++;
    }

    public void insertarOrdenado(T dato, Comparator<T> comparador) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (cabeza == null || comparador.compare(dato, cabeza.dato) < 0) {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null && comparador.compare(dato, actual.siguiente.dato) >= 0) {
                actual = actual.siguiente;
            }
            nuevo.siguiente = actual.siguiente;
            actual.siguiente = nuevo;
        }
        tamaño++;
    }

    public Object[] convertirAArray() {
        int tam = 0;
        Nodo<T> actual = cabeza;
        while (actual != null) {
            tam++;
            actual = actual.siguiente;
        }
        
        Object[] array = new Object[tam];
        actual = cabeza;
        int i = 0;
        while (actual != null) {
            array[i] = actual.dato;
            actual = actual.siguiente;
            i++;
        }
        return array;
    }

    public static <T> ListaEnlazada<T> convertirArrayALista(Object[] array) {
        ListaEnlazada<T> nuevaLista = new ListaEnlazada<>();
        if (array != null) {
            for (Object obj : array) {
                @SuppressWarnings("unchecked")
                T dato = (T) obj;
                nuevaLista.agregar(dato);
            }
        }
        return nuevaLista;
    }
}