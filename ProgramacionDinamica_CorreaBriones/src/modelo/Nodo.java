package modelo;

public class Nodo {
    public String nombre;
    public int peso;
    public int valor;
    public Nodo siguiente;
    
    public Nodo(String nombre, int peso, int valor) {
        this.nombre = nombre;
        this.peso = peso;
        this.valor = valor;
        this.siguiente = null;
    }
}