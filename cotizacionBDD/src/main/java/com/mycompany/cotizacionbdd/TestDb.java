package com.mycompany.cotizacionbdd;

public class TestDb {
    public static void main(String[] args) {
        Cotizacion cot = new Cotizacion(0, "COT-001", "Auto nuevo", 20f, 300000f, 12,
                new java.sql.Date(System.currentTimeMillis()), 0);

        System.out.println("Pago inicial : " + cot.calcularPagoInicial());
        System.out.println("Total a financiar : " + cot.calcularTotalFin());
        System.out.println("Pago mensual : " + cot.calcularPagoMensual());

        // prueba de conexion (necesita MySQL encendido)
        CotizacionDb db = new CotizacionDb();
        System.out.println("Conexion abierta: " + db.abrir());
        System.out.println("Conexion cerrada: " + db.cerrar());
    }
}
