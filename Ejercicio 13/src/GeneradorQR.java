public class GeneradorQR {
    public CodigoQR generar(String valor, Usuario usuario) {
        CodigoQR codigo = new CodigoQR(valor, usuario);
        System.out.println("Generado QR para " + usuario.getNombre() + " con valor: " + valor);
        return codigo;
    }
}