package com.mycompany.cotizacionbdd;

import java.util.Calendar;
import java.util.Locale;
import javax.swing.JOptionPane;

public class jdlCotizacion extends javax.swing.JFrame {

    // objetos de apoyo (composicion)
    public Cotizacion cotizacion;
    public CotizacionDb db;

    /**
     * Constructor de la ventana
     */
    public jdlCotizacion() {
        initComponents();
        this.cotizacion = new Cotizacion();
        this.db = new CotizacionDb();
        this.setSize(1000, 700);
        this.setLocationRelativeTo(null);
        this.limpiar();
        this.deshabilitar();
    }

    /**
     * Este metodo lo genera el diseñador (pestaña Design) de NetBeans.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        txtNumCotizacion = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jdcFecha = new com.toedter.calendar.JDateChooser();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnDeshabilitar = new javax.swing.JButton();
        btnHabilitar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        txtDescripcion = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        spnPorcentaje = new javax.swing.JSpinner();
        jLabel5 = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        rdb12 = new javax.swing.JRadioButton();
        rdb24 = new javax.swing.JRadioButton();
        rdb36 = new javax.swing.JRadioButton();
        rdb48 = new javax.swing.JRadioButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        lblPagoInicial = new javax.swing.JLabel();
        lblTotalFin = new javax.swing.JLabel();
        lblPagoMensual = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbDatos = new javax.swing.JTable();
        btnLimpiar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle(":: Cotizacion ::");
        getContentPane().setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setText("Num. Cotización");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(30, 40, 150, 25);
        getContentPane().add(txtNumCotizacion);
        txtNumCotizacion.setBounds(200, 40, 150, 28);

        btnBuscar.setText("Buscar");
        getContentPane().add(btnBuscar);
        btnBuscar.setBounds(370, 38, 100, 30);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("Fecha");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(560, 40, 60, 25);
        getContentPane().add(jdcFecha);
        jdcFecha.setBounds(630, 40, 200, 28);

        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });
        getContentPane().add(btnNuevo);
        btnNuevo.setBounds(850, 80, 120, 32);

        btnGuardar.setText("Guardar");
        getContentPane().add(btnGuardar);
        btnGuardar.setBounds(850, 130, 120, 32);

        btnDeshabilitar.setText("Deshabilitar");
        getContentPane().add(btnDeshabilitar);
        btnDeshabilitar.setBounds(850, 180, 120, 32);

        btnHabilitar.setText("Habilitar");
        getContentPane().add(btnHabilitar);
        btnHabilitar.setBounds(850, 230, 120, 32);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Descripción");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(30, 90, 150, 25);
        getContentPane().add(txtDescripcion);
        txtDescripcion.setBounds(200, 90, 630, 28);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Porcentaje");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(30, 140, 150, 25);

        spnPorcentaje.setModel(new javax.swing.SpinnerNumberModel(0, 0, 100, 1));
        getContentPane().add(spnPorcentaje);
        spnPorcentaje.setBounds(200, 140, 80, 28);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Precio");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(30, 190, 150, 25);
        getContentPane().add(txtPrecio);
        txtPrecio.setBounds(200, 190, 150, 28);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Plazos");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(30, 240, 150, 25);

        buttonGroup1.add(rdb12);
        rdb12.setSelected(true);
        rdb12.setText("12 Meses");
        getContentPane().add(rdb12);
        rdb12.setBounds(200, 240, 100, 28);

        buttonGroup1.add(rdb24);
        rdb24.setText("24 Meses");
        getContentPane().add(rdb24);
        rdb24.setBounds(310, 240, 100, 28);

        buttonGroup1.add(rdb36);
        rdb36.setText("36 Meses");
        getContentPane().add(rdb36);
        rdb36.setBounds(420, 240, 100, 28);

        buttonGroup1.add(rdb48);
        rdb48.setText("48 Meses");
        getContentPane().add(rdb48);
        rdb48.setBounds(530, 240, 100, 28);

        jPanel1.setBackground(new java.awt.Color(204, 204, 255));
        jPanel1.setLayout(null);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("Pago Inicial");
        jPanel1.add(jLabel8);
        jLabel8.setBounds(60, 15, 200, 25);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Total a Financiar");
        jPanel1.add(jLabel9);
        jLabel9.setBounds(300, 15, 200, 25);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setText("Pago Mensual");
        jPanel1.add(jLabel10);
        jLabel10.setBounds(560, 15, 200, 25);

        lblPagoInicial.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblPagoInicial.setText("$ 0.0");
        jPanel1.add(lblPagoInicial);
        lblPagoInicial.setBounds(60, 55, 200, 30);

        lblTotalFin.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTotalFin.setText("$ 0.0");
        jPanel1.add(lblTotalFin);
        lblTotalFin.setBounds(300, 55, 200, 30);

        lblPagoMensual.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblPagoMensual.setText("$ 0.0");
        jPanel1.add(lblPagoMensual);
        lblPagoMensual.setBounds(560, 55, 200, 30);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(30, 290, 800, 110);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("Mis Cotizaciones");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(330, 420, 200, 25);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Activas", "No activas" }));
        getContentPane().add(cmbStatus);
        cmbStatus.setBounds(600, 420, 150, 28);

        tbDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Num. Cotización", "Descripción", "Precio", "Plazos", "Fecha"
            }
        ));
        jScrollPane1.setViewportView(tbDatos);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(30, 455, 800, 130);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        getContentPane().add(btnLimpiar);
        btnLimpiar.setBounds(30, 605, 120, 32);

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCancelar);
        btnCancelar.setBounds(200, 605, 120, 32);

        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCerrar);
        btnCerrar.setBounds(370, 605, 120, 32);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // ---------------------------------------------------------------
    // metodos de utileria
    // ---------------------------------------------------------------
    public void limpiar() {
        this.jdcFecha.setDate(Calendar.getInstance().getTime());
        this.txtDescripcion.setText("");
        this.txtNumCotizacion.setText("");
        this.txtPrecio.setText("");
        this.rdb12.setSelected(true);
        this.spnPorcentaje.setValue(0);
        this.lblPagoInicial.setText("$ 0.0");
        this.lblPagoMensual.setText("$ 0.0");
        this.lblTotalFin.setText("$ 0.0");
        this.txtNumCotizacion.requestFocus();
    }

    public void habilitar() {
        this.txtNumCotizacion.setEnabled(true);
        this.txtDescripcion.setEnabled(true);
        this.txtPrecio.setEnabled(true);
        this.spnPorcentaje.setEnabled(true);
        this.jdcFecha.setEnabled(true);
        this.rdb12.setEnabled(true);
        this.rdb24.setEnabled(true);
        this.rdb36.setEnabled(true);
        this.rdb48.setEnabled(true);
        this.btnGuardar.setEnabled(true);
    }

    public void deshabilitar() {
        this.txtNumCotizacion.setEnabled(false);
        this.txtDescripcion.setEnabled(false);
        this.txtPrecio.setEnabled(false);
        this.spnPorcentaje.setEnabled(false);
        this.jdcFecha.setEnabled(false);
        this.rdb12.setEnabled(false);
        this.rdb24.setEnabled(false);
        this.rdb36.setEnabled(false);
        this.rdb48.setEnabled(false);
        this.btnGuardar.setEnabled(false);
        this.btnDeshabilitar.setEnabled(false);
        this.btnHabilitar.setEnabled(false);
    }

    public boolean validar() {
        boolean exito = false;
        if (this.txtNumCotizacion.getText().trim().isEmpty()
                || this.txtDescripcion.getText().trim().isEmpty()
                || this.txtPrecio.getText().trim().isEmpty()) {
            exito = false;
        } else {
            exito = true;
        }
        return exito;
    }

    public Cotizacion llenarObjeto() {
        int plazos = 0;
        Cotizacion con = new Cotizacion();
        con.setNumCotizacion(this.txtNumCotizacion.getText().trim());
        con.setDescripcion(this.txtDescripcion.getText().trim());
        con.setPrecio(Float.parseFloat(this.txtPrecio.getText().trim()));
        con.setPorcentaje(Float.parseFloat(this.spnPorcentaje.getValue().toString()));

        // fecha: de java.util.Date a java.sql.Date
        java.util.Date fecha = this.jdcFecha.getDate();
        con.setFecha(new java.sql.Date(fecha.getTime()));

        if (this.rdb12.isSelected()) plazos = 12;
        if (this.rdb24.isSelected()) plazos = 24;
        if (this.rdb36.isSelected()) plazos = 36;
        if (this.rdb48.isSelected()) plazos = 48;
        con.setPlazos(plazos);
        return con;
    }

    public void mostrarDatos(Cotizacion con) {
        this.txtNumCotizacion.setText(con.getNumCotizacion());
        this.txtDescripcion.setText(con.getDescripcion());
        this.txtPrecio.setText(String.valueOf(con.getPrecio()));
        this.spnPorcentaje.setValue((int) con.getPorcentaje());

        switch (con.getPlazos()) {
            case 12: this.rdb12.setSelected(true); break;
            case 24: this.rdb24.setSelected(true); break;
            case 36: this.rdb36.setSelected(true); break;
            case 48: this.rdb48.setSelected(true); break;
        }

        this.jdcFecha.setDate(con.getFecha());
        this.lblPagoInicial.setText(String.format(Locale.US, "$ %,.2f", con.calcularPagoInicial()));
        this.lblTotalFin.setText(String.format(Locale.US, "$ %,.2f", con.calcularTotalFin()));
        this.lblPagoMensual.setText(String.format(Locale.US, "$ %,.2f", con.calcularPagoMensual()));
    }

    public void mostrarMensaje(String msg, String titulo) {
        JOptionPane.showMessageDialog(this, msg, titulo, JOptionPane.INFORMATION_MESSAGE);
    }

    // ---------------------------------------------------------------
    // eventos de los botones
    // ---------------------------------------------------------------
    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        this.limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        this.limpiar();
        this.deshabilitar();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        if (JOptionPane.YES_OPTION == JOptionPane.showConfirmDialog(this, "Deseas salir",
                "Cotizacion", JOptionPane.YES_NO_OPTION)) {
            this.dispose();
        }
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        this.habilitar();
        this.txtNumCotizacion.requestFocus();
    }//GEN-LAST:event_btnNuevoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnDeshabilitar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnHabilitar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JDateChooser jdcFecha;
    private javax.swing.JLabel lblPagoInicial;
    private javax.swing.JLabel lblPagoMensual;
    private javax.swing.JLabel lblTotalFin;
    private javax.swing.JRadioButton rdb12;
    private javax.swing.JRadioButton rdb24;
    private javax.swing.JRadioButton rdb36;
    private javax.swing.JRadioButton rdb48;
    private javax.swing.JSpinner spnPorcentaje;
    private javax.swing.JTable tbDatos;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtNumCotizacion;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
