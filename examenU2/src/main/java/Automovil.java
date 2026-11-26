public class Automovil extends Vehiculo {

    private int cantidadPuertas;
    private String combustible;

    public Automovil(String numeroSerie, String marcaVehiculo, String modeloVehiculo, int anioFabricacion, float precioVehiculo,
                     int cantidadPuertas, String combustible) {
        super(numeroSerie, marcaVehiculo, modeloVehiculo, anioFabricacion, precioVehiculo);
        this.cantidadPuertas = cantidadPuertas;
        this.combustible = combustible;
    }

    @Override
    public float pagarImpuestoAnual(int anioActual) {
        float pagoBase = super.pagarImpuestoAnual(anioActual);
        if (getAntiguedad(anioActual) < 3) {
            return pagoBase * 0.10f;   // menos de 3 años: 10% del pago base
        }
        return pagoBase * 0.02f;       // 3 años o más: 2% del pago base
    }

    @Override
    public void imprimir() {
        System.out.println("--- AUTOMOVIL ---");
        super.imprimir();
        System.out.println("Numero de puertas: " + cantidadPuertas);
        System.out.println("Tipo de combustible: " + combustible);
    }
}
