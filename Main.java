
public class Main {

    public static void main(String[] args) {

        SillaErgonomica silla = new SillaErgonomica(
                "Metal y tela", "Negro", 15,
                true, true
        );

        EscritorioModular escritorio = new EscritorioModular(
                "Madera", "Blanco", 40,
                1.50, 0.70, 3
        );

        ArchivoRodante archivo = new ArchivoRodante(
                "Metal", "Gris", 60,
                5, true
        );

        silla.mostrarInformacion();
        escritorio.mostrarInformacion();
        archivo.mostrarInformacion();
    }
}
