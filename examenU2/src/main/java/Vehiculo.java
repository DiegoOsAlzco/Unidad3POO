public class Vehiculo implements ImpuestoAnual, Imprimible {

    protected String numeroSerie;
    protected String marcaVehiculo;
    protected String modeloVehiculo;
    protected int anioFabricacion;
    protected float precioVehiculo;

    public Vehiculo(String numeroSerie, String marcaVehiculo, String modeloVehiculo, int anioFabricacion, float precioVehiculo) {
        this.numeroSerie = numeroSerie;
        this.marcaVehiculo = marcaVehiculo;
        this.modeloVehiculo = modeloVehiculo;
        this.anioFabricacion = anioFabricacion;
        this.precioVehiculo = precioVehiculo;
    }

    // Pago base = precioVehiculo * TASA_BASE. Las hijas lo sobrescriben con su regla.
    @Override
    public float pagarImpuestoAnual(int anioActual) {
        return precioVehiculo * TASA_BASE;
    }

    public int getAntiguedad(int anioActual) {
        return anioActual - anioFabricacion;
    }

    @Override
    public void imprimir() {
        System.out.println("Serie: " + numeroSerie);
        System.out.println("Marca: " + marcaVehiculo);
        System.out.println("Modelo: " + modeloVehiculo);
        System.out.println("Anio: " + anioFabricacion);
        System.out.printf(java.util.Locale.US, "Precio: $%,.2f%n", precioVehiculo);
    }
}
