public abstract class Procesos {
    protected int num1;
    protected int num2;
    protected int resultado;

    public void pedirDatos(int n1, int n2) {
        this.num1 = n1;
        this.num2 = n2;
    }

    public abstract void operar();

    public void mostrarResultado() {
        System.out.println("El resultado es: " + resultado);
    }
}