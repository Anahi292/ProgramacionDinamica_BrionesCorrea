package vista;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.ActionListener;
import modelo.ListaObjetos;
import modelo.Matriz2D;
import modelo.Nodo;

public class MochilaVista extends JFrame {
    // COMPONENTES DE INTERFAZ
    private JTextField txtNombre, txtPeso, txtValor, txtCapacidad;
    private JTextArea areaObjetos, areaResultado;
    private JTable tablaDP;
    private JScrollPane scrollTabla;
    
    // BOTONES
    private JButton btnAgregar, btnResolver, btnLimpiar;
    
    // PALETA DE COLORES EMPRESARIAL MODERNA
    private Color colorPrimario = new Color(41, 98, 255);        // Azul corporativo vibrante
    private Color colorSecundario = new Color(16, 185, 129);     // Verde esmeralda
    private Color colorPeligro = new Color(239, 68, 68);         // Rojo elegante
    private Color colorFondo = new Color(248, 250, 252);         // Gris muy claro
    private Color colorPanel = new Color(255, 255, 255);         // Blanco puro
    private Color colorBordes = new Color(226, 232, 240);        // Gris claro
    private Color colorTexto = new Color(51, 65, 85);            // Gris oscuro
    private Color colorExito = new Color(240, 253, 244);         // Verde muy claro
    private Color colorTabla = new Color(249, 250, 251);         // Gris ultra claro
    private Color colorHeader = new Color(30, 58, 138);          // Azul oscuro
    
    public MochilaVista() {
        // CONFIGURACION DE VENTANA
        setTitle("Sistema de Optimización de Mochila | Programación Dinámica");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(colorFondo);
        setLayout(new BorderLayout(15, 15));
        
        // AGREGAR PADDING GENERAL
        ((JPanel)getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // CREAR COMPONENTES
        crearPanelSuperior();
        crearPanelCentral();
        crearPanelInferior();
    }
    
    // CREAR PANEL SUPERIOR
    private void crearPanelSuperior() {
        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new BorderLayout(10, 10));
        panelSuperior.setBackground(colorPanel);
        panelSuperior.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(colorBordes, 1, true),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        // TITULO DEL PANEL
        JLabel lblTitulo = new JLabel("Gestión de Objetos", JLabel.LEFT);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(colorHeader);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        // PANEL PRINCIPAL DE ENTRADA
        JPanel panelEntrada = new JPanel(new GridBagLayout());
        panelEntrada.setBackground(colorPanel);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // FILA 1: DATOS DEL OBJETO
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel lblNombre = crearEtiqueta("Nombre del objeto:");
        panelEntrada.add(lblNombre, gbc);
        
        gbc.gridx = 1;
        txtNombre = crearCampoTexto(15);
        panelEntrada.add(txtNombre, gbc);
        
        gbc.gridx = 2;
        JLabel lblPeso = crearEtiqueta("Peso (kg):");
        panelEntrada.add(lblPeso, gbc);
        
        gbc.gridx = 3;
        txtPeso = crearCampoTexto(8);
        panelEntrada.add(txtPeso, gbc);
        
        gbc.gridx = 4;
        JLabel lblValor = crearEtiqueta("Valor ($):");
        panelEntrada.add(lblValor, gbc);
        
        gbc.gridx = 5;
        txtValor = crearCampoTexto(8);
        panelEntrada.add(txtValor, gbc);
        
        gbc.gridx = 6;
        btnAgregar = crearBoton("Agregar", colorPrimario);
        panelEntrada.add(btnAgregar, gbc);
        
        // FILA 2: CAPACIDAD Y ACCIONES
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel lblCapacidad = crearEtiqueta("Capacidad máxima (kg):");
        panelEntrada.add(lblCapacidad, gbc);
        
        gbc.gridx = 1;
        txtCapacidad = crearCampoTexto(15);
        panelEntrada.add(txtCapacidad, gbc);
        
        gbc.gridx = 2; gbc.gridwidth = 2;
        btnResolver = crearBoton("Resolver con PD", colorSecundario);
        panelEntrada.add(btnResolver, gbc);
        
        gbc.gridx = 4; gbc.gridwidth = 2;
        btnLimpiar = crearBoton("Limpiar Todo", colorPeligro);
        panelEntrada.add(btnLimpiar, gbc);
        
        // AREA DE OBJETOS AGREGADOS
        JPanel panelObjetos = new JPanel(new BorderLayout(5, 5));
        panelObjetos.setBackground(colorPanel);
        panelObjetos.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        
        JLabel lblObjetos = new JLabel("Objetos agregados:", JLabel.LEFT);
        lblObjetos.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblObjetos.setForeground(colorTexto);
        
        areaObjetos = new JTextArea(4, 50);
        areaObjetos.setEditable(false);
        areaObjetos.setFont(new Font("Consolas", Font.PLAIN, 12));
        areaObjetos.setBackground(colorTabla);
        areaObjetos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        areaObjetos.setLineWrap(true);
        areaObjetos.setWrapStyleWord(true);
        
        JScrollPane scrollObjetos = new JScrollPane(areaObjetos);
        scrollObjetos.setBorder(BorderFactory.createLineBorder(colorBordes, 1, true));
        
        panelObjetos.add(lblObjetos, BorderLayout.NORTH);
        panelObjetos.add(scrollObjetos, BorderLayout.CENTER);
        
        // ENSAMBLAR PANEL SUPERIOR
        panelSuperior.add(lblTitulo, BorderLayout.NORTH);
        panelSuperior.add(panelEntrada, BorderLayout.CENTER);
        panelSuperior.add(panelObjetos, BorderLayout.SOUTH);
        
        add(panelSuperior, BorderLayout.NORTH);
    }
    
    // CREAR PANEL CENTRAL
    private void crearPanelCentral() {
        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));
        panelCentral.setBackground(colorPanel);
        panelCentral.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(colorBordes, 1, true),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        // TITULO DEL PANEL
        JLabel lblTitulo = new JLabel("Tabla de Programación Dinámica", JLabel.LEFT);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(colorHeader);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        String[] columnas = {"Item/Peso", "0"};
        String[][] datos = {{"Vacío", "0"}};
        tablaDP = new JTable(datos, columnas);
        tablaDP.setRowHeight(35);
        tablaDP.setFont(new Font("Consolas", Font.PLAIN, 13));
        tablaDP.setGridColor(colorBordes);
        tablaDP.setShowGrid(true);
        tablaDP.setBackground(Color.WHITE);
        tablaDP.getTableHeader().setBackground(colorHeader);
        tablaDP.getTableHeader().setForeground(Color.WHITE);
        tablaDP.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tablaDP.getTableHeader().setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        scrollTabla = new JScrollPane(tablaDP);
        scrollTabla.setBorder(BorderFactory.createLineBorder(colorBordes, 1, true));
        scrollTabla.getViewport().setBackground(Color.WHITE);
        
        panelCentral.add(lblTitulo, BorderLayout.NORTH);
        panelCentral.add(scrollTabla, BorderLayout.CENTER);
        
        add(panelCentral, BorderLayout.CENTER);
    }
    
    // CREAR PANEL INFERIOR
    private void crearPanelInferior() {
        JPanel panelInferior = new JPanel(new BorderLayout(10, 10));
        panelInferior.setBackground(colorPanel);
        panelInferior.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(16, 185, 129), 2, true),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        // TITULO DEL PANEL
        JLabel lblTitulo = new JLabel("Solución Óptima", JLabel.LEFT);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(5, 150, 105));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        
        areaResultado = new JTextArea(7, 50);
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Consolas", Font.BOLD, 13));
        areaResultado.setBackground(colorExito);
        areaResultado.setForeground(colorTexto);
        areaResultado.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);
        
        JScrollPane scrollResultado = new JScrollPane(areaResultado);
        scrollResultado.setBorder(BorderFactory.createLineBorder(new Color(16, 185, 129), 1, true));
        
        panelInferior.add(lblTitulo, BorderLayout.NORTH);
        panelInferior.add(scrollResultado, BorderLayout.CENTER);
        
        add(panelInferior, BorderLayout.SOUTH);
    }
    
    // METODO AUXILIAR: CREAR ETIQUETA
    private JLabel crearEtiqueta(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(colorTexto);
        return lbl;
    }
    
    // METODO AUXILIAR: CREAR CAMPO DE TEXTO
    private JTextField crearCampoTexto(int columnas) {
        JTextField txt = new JTextField(columnas);
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txt.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(colorBordes, 1, true),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return txt;
    }
    
    // METODO AUXILIAR: CREAR BOTON
    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // EFECTO HOVER
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(color);
            }
        });
        
        return btn;
    }
    
    // GETTERS PARA COMPONENTES
    public String getNombre() { return txtNombre.getText(); }
    public String getPeso() { return txtPeso.getText(); }
    public String getValor() { return txtValor.getText(); }
    public String getCapacidad() { return txtCapacidad.getText(); }
    
    // LIMPIAR CAMPOS DE ENTRADA
    public void limpiarCamposEntrada() {
        txtNombre.setText("");
        txtPeso.setText("");
        txtValor.setText("");
    }
    
    public void limpiarCapacidad() {
        txtCapacidad.setText("");
    }
    
    // ACTUALIZAR AREA DE OBJETOS
    public void actualizarAreaObjetos(ListaObjetos objetos) {
        areaObjetos.setText("");
        if (objetos.obtenerTamano() == 0) {
            areaObjetos.append("No hay objetos agregados aún...\n");
            return;
        }
        
        for (int i = 0; i < objetos.obtenerTamano(); i++) {
            Nodo obj = objetos.obtener(i);
            areaObjetos.append(String.format("%-3d %-20s | Peso: %3d kg | Valor: $%-6d\n", 
                (i+1), obj.nombre, obj.peso, obj.valor));
        }
    }
    
    // ACTUALIZAR TABLA DP
    public void actualizarTablaDP(Matriz2D matrizDP, ListaObjetos objetos) {
        int filas = matrizDP.getFilas();
        int columnas = matrizDP.getColumnas();
        
        // ENCABEZADOS
        String[] encabezados = new String[columnas + 1];
        encabezados[0] = "Item / Capacidad →";
        for (int j = 0; j < columnas; j++) {
            encabezados[j + 1] = String.valueOf(j);
        }
        
        // DATOS
        String[][] datos = new String[filas][columnas + 1];
        
        // FILA 0: Sin items
        datos[0][0] = "∅ (sin items)";
        for (int j = 0; j < columnas; j++) {
            datos[0][j + 1] = String.valueOf(matrizDP.getValor(0, j));
        }
        
        // FILAS 1..n: Con items
        for (int i = 1; i < filas; i++) {
            Nodo obj = objetos.obtener(i - 1);
            datos[i][0] = String.format("%s (%dkg, $%d)", obj.nombre, obj.peso, obj.valor);
            for (int j = 0; j < columnas; j++) {
                datos[i][j + 1] = String.valueOf(matrizDP.getValor(i, j));
            }
        }
        
        tablaDP.setModel(new javax.swing.table.DefaultTableModel(datos, encabezados));
        tablaDP.setRowHeight(35);
        tablaDP.getTableHeader().setBackground(colorHeader);
        tablaDP.getTableHeader().setForeground(Color.WHITE);
        
        // CENTRAR TEXTO EN CELDAS
        javax.swing.table.DefaultTableCellRenderer centerRenderer = 
            new javax.swing.table.DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        
        javax.swing.table.DefaultTableCellRenderer leftRenderer = 
            new javax.swing.table.DefaultTableCellRenderer();
        leftRenderer.setHorizontalAlignment(JLabel.LEFT);
        
        tablaDP.getColumnModel().getColumn(0).setCellRenderer(leftRenderer);
        for (int i = 1; i < columnas + 1; i++) {
            tablaDP.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // AJUSTAR ANCHO DE PRIMERA COLUMNA
        tablaDP.getColumnModel().getColumn(0).setPreferredWidth(200);
    }
    
    // MOSTRAR RESULTADOS CON ANÁLISIS DE RENDIMIENTO DETALLADO
    public void mostrarResultados(ListaObjetos seleccionados, int valorMaximo, 
                                  int pesoTotal, int capacidad, String estadisticas) {
        areaResultado.setText("");
        areaResultado.append("╔═══════════════════════════════════════════════════════════╗\n");
        areaResultado.append("               SOLUCIÓN ÓPTIMA ENCONTRADA                  \n");
        areaResultado.append("╚═══════════════════════════════════════════════════════════╝\n\n");
        areaResultado.append(String.format("VALOR MÁXIMO OBTENIDO: $%,d\n", valorMaximo));
        areaResultado.append(String.format("PESO UTILIZADO: %d kg de %d kg disponibles (%.1f%%)\n\n", 
            pesoTotal, capacidad, (pesoTotal * 100.0 / capacidad)));
        
        areaResultado.append("OBJETOS SELECCIONADOS:\n");
        areaResultado.append("───────────────────────────────────────────────────────────\n");
        
        if (seleccionados.estaVacia()) {
            areaResultado.append("   Ningún objeto seleccionado\n");
        } else {
            for (int i = 0; i < seleccionados.obtenerTamano(); i++) {
                Nodo obj = seleccionados.obtener(i);
                areaResultado.append(String.format("   %d. %-15s | %3d kg | $%-8d\n", 
                    (i+1), obj.nombre, obj.peso, obj.valor));
            }
        }
        
        areaResultado.append("\n" + estadisticas);
    }
    
    // LIMPIAR TODO
    public void limpiarTodo() {
        txtNombre.setText("");
        txtPeso.setText("");
        txtValor.setText("");
        txtCapacidad.setText("");
        areaObjetos.setText("No hay objetos agregados aún...\n");
        areaResultado.setText("");
        
        String[] columnas = {"Item/Peso", "0"};
        String[][] datos = {{"Vacío", "0"}};
        tablaDP.setModel(new javax.swing.table.DefaultTableModel(datos, columnas));
    }
    
    // MOSTRAR MENSAJE
    public void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }
    
    // LISTENERS PARA BOTONES
    public void addAgregarListener(ActionListener listener) {
        btnAgregar.addActionListener(listener);
    }
    
    public void addResolverListener(ActionListener listener) {
        btnResolver.addActionListener(listener);
    }
    
    public void addLimpiarListener(ActionListener listener) {
        btnLimpiar.addActionListener(listener);
    }
}