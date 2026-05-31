package main;

import controlador.ControladorEleccion;

public class EleccionApp {
    public static void main(String[] args) {
        // Swing: arrancar con controlador
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ControladorEleccion c = new ControladorEleccion();
                c.mostrar();
            }
        });
    }
}
