package ejecutable;

import javax.swing.SwingUtilities;
import modelo.MochilaModelo;
import vista.MochilaVista;
import controlador.MochilaControlador;

public class MochilaEstudiante {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
            // CREAR MODELO
            MochilaModelo modelo = new MochilaModelo();
            
            // CREAR VISTA
            MochilaVista vista = new MochilaVista();
            
            // CREAR CONTROLADOR
            MochilaControlador controlador = new MochilaControlador(modelo, vista);
            
            // MOSTRAR VISTA
            vista.setVisible(true);
        });
    }
}