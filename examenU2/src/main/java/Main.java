import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        int anioActual = 2025;

        // ---------- Automóvil ----------
        Automovil auto = new Automovil("AUTO123", "Toyota", "Corolla", 2024, 350000f, 4, "Gasolina");
        auto.imprimir();
        System.out.printf(Locale.US, "TASA_BASE: %.0f%%%n", ImpuestoAnual.TASA_BASE * 100);
        System.out.printf(Locale.US, "Pago base: $%,.2f%n", 350000f * ImpuestoAnual.TASA_BASE);
        System.out.printf(Locale.US, "Impuesto anual: $%,.2f%n", auto.pagarImpuestoAnual(anioActual));
        System.out.println();

        // ---------- Camión con conductor ----------
        Conductor conductor = new Conductor("LIC789", "Juan Perez", "Calle Ficticia 123, CDMX", "55-1234-5678", 2);
        Camion camion = new Camion("CAM456", "Volvo", "FH16", 2022, 950000f, 12, 2, conductor);
        camion.imprimir();
        System.out.printf(Locale.US, "Pago por tonelada: $%,.2f%n", camion.pagarImpuestoAnual(anioActual));
        System.out.printf(Locale.US, "Impuesto anual: $%,.2f%n", camion.pagarImpuestoAnual(anioActual));
        System.out.printf(Locale.US, "Sueldo anual: $%,.2f%n", camion.calcularSueldo());
        System.out.printf(Locale.US, "ISR (16%% anual): $%,.2f%n", camion.calcularISR());
    }
}
