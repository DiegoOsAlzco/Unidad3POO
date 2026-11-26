package com.mycompany.cotizacionbdd;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.SwingUtilities;

// Ventana principal con el menu. Si tu proyecto ya tiene una, solo copia el item "Cotización".
public class frmPrincipal extends JFrame {

    private JMenuBar barraMenu;
    private JMenu mnuArchivo;
    private JMenuItem mniCotizacion;
    private JMenuItem mniSalir;

    public frmPrincipal() {
        setTitle("Sistema de Cotizaciones");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        barraMenu = new JMenuBar();
        mnuArchivo = new JMenu("Archivo");
        mniCotizacion = new JMenuItem("Cotización");
        mniSalir = new JMenuItem("Salir");

        mniCotizacion.addActionListener(e -> new jdlCotizacion().setVisible(true));
        mniSalir.addActionListener(e -> System.exit(0));

        mnuArchivo.add(mniCotizacion);
        mnuArchivo.addSeparator();
        mnuArchivo.add(mniSalir);
        barraMenu.add(mnuArchivo);
        setJMenuBar(barraMenu);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new frmPrincipal().setVisible(true));
    }
}
