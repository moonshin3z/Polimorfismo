public class Controlador {
    public void ejecutarProceso(Procesos proceso, int n1, int n2) {
        proceso.setNumeros(n1, n2);
        proceso.operar();
        System.out.println("Resultado: " + proceso.getResultado());
    }
}
