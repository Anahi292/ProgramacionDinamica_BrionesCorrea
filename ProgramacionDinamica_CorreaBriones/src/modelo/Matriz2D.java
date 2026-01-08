package modelo;

public class Matriz2D {
    private int filas;
    private int columnas;
    private int[][] datos;
    
    public Matriz2D(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.datos = new int[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                datos[i][j] = 0;
            }
        }
    }
    
    public void setValor(int fila, int columna, int valor) {
        if (fila >= 0 && fila < filas && columna >= 0 && columna < columnas) {
            datos[fila][columna] = valor;
        }
    }
    public int getValor(int fila, int columna) {
        if (fila >= 0 && fila < filas && columna >= 0 && columna < columnas) {
            return datos[fila][columna];
        }
        return 0;
    }
    public int getFilas() { 
        return filas; 
    }
    public int getColumnas() { 
        return columnas; 
    }
}