package controlador;

import modelo.MochilaModelo;
import vista.MochilaVista;

import javax.swing.JOptionPane;

public class MochilaControlador {
    private MochilaModelo modelo;
    private MochilaVista vista;
    
    public MochilaControlador(MochilaModelo modelo, MochilaVista vista) {
        this.modelo = modelo;
        this.vista = vista;
        
        // CONECTAR LISTENERS
        this.vista.addAgregarListener(e -> agregarObjeto());
        this.vista.addResolverListener(e -> resolverMochila());
        this.vista.addLimpiarListener(e -> limpiarTodo());
    }
    
    // AGREGAR OBJETO
    private void agregarObjeto() {
        try {
            String nombre = vista.getNombre().trim();
            int peso = Integer.parseInt(vista.getPeso().trim());
            int valor = Integer.parseInt(vista.getValor().trim());
            
            if (modelo.agregarObjeto(nombre, peso, valor)) {
                vista.actualizarAreaObjetos(modelo.getObjetos());
                vista.limpiarCamposEntrada();
            } else {
                vista.mostrarMensaje("DATOS INVALIDOS", "ERROR", 
                                   JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            vista.mostrarMensaje("PESO Y VALOR DEBEN SER NUMEROS", "ERROR", 
                               JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // RESOLVER MOCHILA
    private void resolverMochila() {
        try {
            int capacidad = Integer.parseInt(vista.getCapacidad().trim());
            
            if (!modelo.setCapacidad(capacidad)) {
                vista.mostrarMensaje("CAPACIDAD DEBE SER MAYOR A CERO", "ERROR", 
                                   JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!modelo.hayObjetos()) {
                vista.mostrarMensaje("DEBE AGREGAR AL MENOS UN OBJETO", "ERROR", 
                                   JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // EJECUTAR ALGORITMO DE PROGRAMACIÓN DINÁMICA
            modelo.resolverMochila();
            
            // ACTUALIZAR VISTA CON RESULTADOS Y ESTADÍSTICAS
            vista.actualizarTablaDP(modelo.getMatrizDP(), modelo.getObjetos());
            vista.mostrarResultados(modelo.getObjetosSeleccionados(), 
                                   modelo.getValorMaximo(), 
                                   modelo.getPesoTotal(), 
                                   modelo.getCapacidad(),
                                   modelo.getEstadisticasRendimiento());
            
        } catch (NumberFormatException ex) {
            vista.mostrarMensaje("CAPACIDAD DEBE SER UN NUMERO", "ERROR", 
                               JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // LIMPIAR TODO
    private void limpiarTodo() {
        modelo.limpiarTodo();
        vista.limpiarTodo();
    }
}