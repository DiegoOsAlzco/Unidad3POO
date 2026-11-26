import java.util.Locale;

public class Camion extends Vehiculo {

    private int capacidadToneladas;
    private int cantidadEjes;
    private Conductor conductorAsignado;

    public Camion(String numeroSerie, String marcaVehiculo, String modeloVehiculo, int anioFabricacion, float precioVehiculo,
                  int capacidadToneladas, int cantidadEjes, Conductor conductorAsignado) {
        super(numeroSerie, marcaVehiculo, modeloVehiculo, anioFabricacion, precioVehiculo);
        this.capacidadToneladas = capacidadToneladas;
        this.cantidadEjes = cantidadEjes;
        this.conductorAsignado = conductorAsignado;
    }

    @Override
    public float pagarImpuestoAnual(int anioActual) {
        if (getAntiguedad(anioActual) <= 3) {
            return capacidadToneladas * 500f;          // 3 años o menos: $500 por tonelada
        }
        return super.pagarImpuestoAnual(anioActual); // más de 3 años: pago base
    }

    // Pago anual del conductor según su tipo
    public float calcularSueldo() {
        float mensual;
        switch (conductorAsignado.getTipo()) {
            case 1:  mensual = 15000f; break;
            case 2:  mensual = 25000f; break;
            case 3:  mensual = 32000f; break;
            default: mensual = 0f;
        }
        return mensual * 12;
    }

    // ISR = 16% del sueldo anual
    public float calcularISR() {
        return calcularSueldo() * 0.16f;
    }

    @Override
    public void imprimir() {
        System.out.println("--- CAMION ---");
        super.imprimir();
        System.out.println("Toneladas de carga: " + capacidadToneladas);
        System.out.println("Numero de ejes: " + cantidadEjes);
        conductorAsignado.imprimir();
    }
}
