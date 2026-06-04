public class ConvertirPlgCm {
    public static void main(String[] args) {
        double pulgadas;
        double centimetros;

        //Inicio
        System.out.println("Programa que convierte Pulgadas a Centímetros");
        System.out.println("Ingrese la medida en pulgadas: ");
        pulgadas = Double.parseDouble(System.console().readLine());

        //Proceso
        centimetros = pulgadas * 2.54;

        //Salida
        System.out.println("La medida en pulgadas convertida a centimetros es: "+centimetros);

    }
}
