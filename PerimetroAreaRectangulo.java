public class PerimetroAreaRectangulo {
    public static void main(String[] args) {
        int base, altura, perimetro, area;
        //Entrada
        System.out.println("Programa que calcula el Perimetro y Area de un Rectángulo");
        System.out.println("Ingrese la base: ");
        base = Integer.parseInt(System.console().readLine());
        System.out.println("Ingrese la altura: ");
        altura = Integer.parseInt(System.console().readLine());

        //Proceso
        perimetro = 2*(base+altura);
        area = base * altura;

        //salida
        System.out.println("El perímetro del rectángulo es: "+ perimetro);
        System.out.println("El área del rectángulo es: "+ area);
    }
}
