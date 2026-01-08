package modelo;

public class MochilaModelo {
    private ListaObjetos objetos;
    private Matriz2D matrizDP;
    private int capacidadMochila;
    private int valorMaximo;
    private int pesoTotal;
    private ListaObjetos objetosSeleccionados;
    
    // MÉTRICAS DE RENDIMIENTO
    private long tiempoEjecucionNanos;      // Tiempo en nanosegundos
    private long tiempoAlgoritmoNanos;       // Solo algoritmo DP
    private long tiempoBacktrackingNanos;    // Solo backtracking
    
    public MochilaModelo() {
        this.objetos = new ListaObjetos();
        this.objetosSeleccionados = new ListaObjetos();
        this.capacidadMochila = 0;
        this.valorMaximo = 0;
        this.pesoTotal = 0;
        this.tiempoEjecucionNanos = 0;
        this.tiempoAlgoritmoNanos = 0;
        this.tiempoBacktrackingNanos = 0;
    }
    
    // AGREGAR OBJETO A LA LISTA
    public boolean agregarObjeto(String nombre, int peso, int valor) {
        if (nombre == null || nombre.trim().isEmpty() || peso <= 0 || valor <= 0) {
            return false;
        }
        objetos.agregar(nombre.trim(), peso, valor);
        return true;
    }
    
    // ESTABLECER CAPACIDAD
    public boolean setCapacidad(int capacidad) {
        if (capacidad <= 0) return false;
        this.capacidadMochila = capacidad;
        return true;
    }
    
    // VERIFICAR SI HAY OBJETOS
    public boolean hayObjetos() {
        return !objetos.estaVacia();
    }
    
    // OBTENER LISTA DE OBJETOS
    public ListaObjetos getObjetos() {
        return objetos;
    }
    
    // OBTENER CAPACIDAD
    public int getCapacidad() {
        return capacidadMochila;
    }
    
    // OBTENER MATRIZ DP
    public Matriz2D getMatrizDP() {
        return matrizDP;
    }
    
    // OBTENER VALOR MAXIMO
    public int getValorMaximo() {
        return valorMaximo;
    }
    
    // OBTENER PESO TOTAL
    public int getPesoTotal() {
        return pesoTotal;
    }
    
    // OBTENER OBJETOS SELECCIONADOS
    public ListaObjetos getObjetosSeleccionados() {
        return objetosSeleccionados;
    }
    
    // GETTERS PARA MÉTRICAS DE TIEMPO
    public long getTiempoEjecucionNanos() {
        return tiempoEjecucionNanos;
    }
    
    public long getTiempoAlgoritmoNanos() {
        return tiempoAlgoritmoNanos;
    }
    
    public long getTiempoBacktrackingNanos() {
        return tiempoBacktrackingNanos;
    }
    
    // Conversión a milisegundos
    public double getTiempoEjecucionMilis() {
        return tiempoEjecucionNanos / 1_000_000.0;
    }
    
    // Conversión a segundos
    public double getTiempoEjecucionSegundos() {
        return tiempoEjecucionNanos / 1_000_000_000.0;
    }
    
    // ALGORITMO DE PROGRAMACION DINAMICA (MOCHILA 0/1)
    public void resolverMochila() {
        // ═══════════════════════════════════════════════════════
        // INICIO DE MEDICIÓN DE TIEMPO TOTAL
        // ═══════════════════════════════════════════════════════
        long tiempoInicioTotal = System.nanoTime();
        
        int n = objetos.obtenerTamano();
        int W = capacidadMochila;
        
        // CREAR MATRIZ DP (n+1 x W+1)
        matrizDP = new Matriz2D(n + 1, W + 1);
        
        // ═══════════════════════════════════════════════════════
        // INICIO DE MEDICIÓN: ALGORITMO DE PROGRAMACIÓN DINÁMICA
        // ═══════════════════════════════════════════════════════
        long tiempoInicioAlgoritmo = System.nanoTime();
        
        // LLENAR MATRIZ DP CON PROGRAMACIÓN DINÁMICA
        for (int i = 1; i <= n; i++) {
            Nodo objActual = objetos.obtener(i - 1);
            int pesoObj = objActual.peso;
            int valorObj = objActual.valor;
            
            for (int w = 0; w <= W; w++) {
                if (pesoObj > w) {
                    // EL OBJETO NO CABE - NO TOMARLO
                    matrizDP.setValor(i, w, matrizDP.getValor(i - 1, w));
                } else {
                    // COMPARAR: NO TOMAR vs TOMAR EL OBJETO
                    int noTomar = matrizDP.getValor(i - 1, w);
                    int tomar = valorObj + matrizDP.getValor(i - 1, w - pesoObj);
                    matrizDP.setValor(i, w, Math.max(noTomar, tomar));
                }
            }
        }
        
        // FIN DE MEDICIÓN: ALGORITMO DP
        long tiempoFinAlgoritmo = System.nanoTime();
        tiempoAlgoritmoNanos = tiempoFinAlgoritmo - tiempoInicioAlgoritmo;
        
        // OBTENER VALOR MAXIMO (última casilla de la matriz)
        valorMaximo = matrizDP.getValor(n, W);
        
        // ═══════════════════════════════════════════════════════
        // INICIO DE MEDICIÓN: BACKTRACKING
        // ═══════════════════════════════════════════════════════
        long tiempoInicioBacktracking = System.nanoTime();
        
        // ENCONTRAR OBJETOS SELECCIONADOS
        encontrarObjetosSeleccionados();
        
        // FIN DE MEDICIÓN: BACKTRACKING
        long tiempoFinBacktracking = System.nanoTime();
        tiempoBacktrackingNanos = tiempoFinBacktracking - tiempoInicioBacktracking;
        
        // ═══════════════════════════════════════════════════════
        // FIN DE MEDICIÓN DE TIEMPO TOTAL
        // ═══════════════════════════════════════════════════════
        long tiempoFinTotal = System.nanoTime();
        tiempoEjecucionNanos = tiempoFinTotal - tiempoInicioTotal;
    }
    
    // BACKTRACKING PARA ENCONTRAR OBJETOS SELECCIONADOS
    private void encontrarObjetosSeleccionados() {
        int n = objetos.obtenerTamano();
        int w = capacidadMochila;
        objetosSeleccionados.limpiar();
        pesoTotal = 0;
        
        // RECORRER LA MATRIZ HACIA ATRÁS
        for (int i = n; i > 0 && w > 0; i--) {
            // Si el valor cambió respecto a la fila anterior, significa que tomamos este objeto
            if (matrizDP.getValor(i, w) != matrizDP.getValor(i - 1, w)) {
                Nodo obj = objetos.obtener(i - 1);
                objetosSeleccionados.agregar(obj.nombre, obj.peso, obj.valor);
                pesoTotal += obj.peso;
                w = w - obj.peso;  // Reducir capacidad disponible
            }
        }
    }
    
    // OBTENER COMPLEJIDAD TEÓRICA
    public String getComplejidadTeorica() {
        int n = objetos.obtenerTamano();
        int W = capacidadMochila;
        return String.format("O(n × W) = O(%d × %d) = O(%d)", n, W, n * W);
    }
    
    // OBTENER ESTADÍSTICAS COMPLETAS
    public String getEstadisticasRendimiento() {
        StringBuilder stats = new StringBuilder();
        stats.append("╔═══════════════════════════════════════════════════╗\n");
        stats.append("        ANÁLISIS DE RENDIMIENTO - PD              \n");
        stats.append("╚═══════════════════════════════════════════════════╝\n\n");
        
        stats.append(String.format("Complejidad Teórica: %s\n", getComplejidadTeorica()));
        stats.append(String.format("Objetos procesados: %d\n", objetos.obtenerTamano()));
        stats.append(String.format("Capacidad evaluada: %d kg\n\n", capacidadMochila));
        
        // Convertir a milisegundos y segundos
        double tiempoAlgoritmoMs = tiempoAlgoritmoNanos / 1_000_000.0;
        double tiempoBacktrackingMs = tiempoBacktrackingNanos / 1_000_000.0;
        double tiempoTotalMs = tiempoEjecucionNanos / 1_000_000.0;
        double tiempoTotalSegundos = tiempoEjecucionNanos / 1_000_000_000.0;
        
        stats.append("TIEMPOS DE EJECUCIÓN:\n");
        stats.append("─────────────────────────────────────────────────\n");
        stats.append(String.format("  Algoritmo DP:       %.6f ms\n", tiempoAlgoritmoMs));
        stats.append(String.format("  Backtracking:       %.6f ms\n", tiempoBacktrackingMs));
        stats.append(String.format("  ────────────────────────────────\n"));
        stats.append(String.format("  TOTAL:              %.6f ms\n", tiempoTotalMs));
        stats.append(String.format("                      %.9f s\n", tiempoTotalSegundos));
        
        return stats.toString();
    }
    
    // LIMPIAR TODO
    public void limpiarTodo() {
        objetos.limpiar();
        objetosSeleccionados.limpiar();
        matrizDP = null;
        capacidadMochila = 0;
        valorMaximo = 0;
        pesoTotal = 0;
        tiempoEjecucionNanos = 0;
        tiempoAlgoritmoNanos = 0;
        tiempoBacktrackingNanos = 0;
    }
}