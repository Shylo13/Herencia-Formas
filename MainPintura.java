public class MainPintura {
    public static void main(String[] args) {
        Pintura pintura = new Pintura(250);

        Rectangulo rectangulo = new Rectangulo(20, 35);
        Esfera esfera = new Esfera(15);
        Cilindro cilindro = new Cilindro(10, 30);

        System.out.println("Cantidad para " + rectangulo + ": " + pintura.cantidadPintura(rectangulo));
        System.out.println("Cantidad para " + esfera + ": " + pintura.cantidadPintura(esfera));
        System.out.println("Cantidad para " + cilindro + ": " + pintura.cantidadPintura(cilindro));
    }
}