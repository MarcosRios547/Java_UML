public class Calculadora {
    public void calcular(Impuesto impuesto) {
        double monto = impuesto.getMonto();
        System.out.println("Calculando impuesto para " + impuesto.getContribuyente().getNombre()
            + ", monto base: " + monto);
    }
}