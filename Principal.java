import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Procesos proceso = null;

        System.out.println("Ingrese el primer número:");
        int n1 = sc.nextInt();
        System.out.println("Ingrese el segundo número:");
        int n2 = sc.nextInt();

        System.out.println("Seleccione la operación:");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                proceso = new Sumas();
                break;
            case 2:
                proceso = new Restas();
                break;
            case 3:
                proceso = new Multiplicacion();
                break;
            default:
                System.out.println("Opción no válida.");
                System.exit(0);
        }

        proceso.pedirDatos(n1, n2);
        proceso.operar();
        proceso.mostrarResultado();
    }
}
