public class Conductor {

    private String licencia;
    private String nombreConductor;
    private String direccion;
    private String telefonoContacto;
    private int tipo;

    public Conductor(String licencia, String nombreConductor, String direccion,
                     String telefonoContacto, int tipo) {
        this.licencia = licencia;
        this.nombreConductor = nombreConductor;
        this.direccion = direccion;
        this.telefonoContacto = telefonoContacto;
        this.tipo = tipo;
    }

    // Único getter: Camion lo necesita para calcular el sueldo según el tipo.
    public int getTipo() {
        return tipo;
    }

    public void imprimir() {
        System.out.println("--- CONDUCTOR ---");
        System.out.println("Numero de licencia: " + licencia);
        System.out.println("Nombre: " + nombreConductor);
        System.out.println("Domicilio: " + direccion);
        System.out.println("Telefono: " + telefonoContacto);
        System.out.println("Tipo: " + tipo);
    }
}
