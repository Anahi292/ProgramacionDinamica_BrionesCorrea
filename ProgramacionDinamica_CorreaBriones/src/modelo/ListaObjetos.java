package modelo;

public class ListaObjetos {
    private Nodo cabeza;
    private int tamano;
    
    public ListaObjetos() {
        this.cabeza = null;
        this.tamano = 0;
    }
    
    public void agregar(String nombre, int peso, int valor) {
        Nodo nuevo = new Nodo(nombre, peso, valor);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamano++;
    }
    
    public Nodo obtener(int indice) {
        if (indice < 0 || indice >= tamano) return null;
        Nodo actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual;
    }
    
    public int obtenerTamano() {
        return tamano;
    }
    
    public void limpiar() {
        cabeza = null;
        tamano = 0;
    }
    
    public boolean estaVacia() {
        return cabeza == null;
    }
}