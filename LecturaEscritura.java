public class LecturaEscritura {
    public static void main(String[] args) {
        System.out.println("Lectura y Escritura");// Escribir en pantalla
        int edad;
        edad = 17;
        System.out.println("La edad del delegado es: " + edad);

        System.out.println("Ingresa tu nota: ");
        int nota;
        String linea;
        linea = System.console().readLine();
        nota = Integer.parseInt(linea);
        System.out.println("La nota del delgado es: " + nota);
    }
}
