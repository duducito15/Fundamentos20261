public class CalcularPromedio {
    public static void main(String[] args) {
        int nota1, nota2, nota3;
        double promedio;

        //Entrada
        nota1 = Integer.parseInt(System.console().readLine());
        nota2 = Integer.parseInt(System.console().readLine());
        nota3 = Integer.parseInt(System.console().readLine());

        //Proceso
        promedio = (double) (nota1+nota2+nota3) / 3;

        //Salida
        System.out.println(promedio);
    }
}
