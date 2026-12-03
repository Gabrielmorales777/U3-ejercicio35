
public class EscritorioModular extends Mueble {

    private double largo;
    private double ancho;
    private int cajoneras;

    public EscritorioModular(String material, String color, double pesoKg,
                             double largo, double ancho, int cajoneras) {
        super(material, color, pesoKg);
        this.largo = largo;
        this.ancho = ancho;
        this.cajoneras = cajoneras;
    }

    @Override
    public double calcularEnvio() {
        return super.calcularEnvio() + 5000;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("\n--- ESCRITORIO MODULAR ---");
        super.mostrarInformacion();
        System.out.println("Largo: " + largo + " metros");
        System.out.println("Ancho: " + ancho + " metros");
        System.out.println("Cajoneras: " + cajoneras);
    }
}
