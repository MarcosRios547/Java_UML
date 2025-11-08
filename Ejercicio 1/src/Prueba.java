public class Prueba {
    public static void main(String[] args) {
        Pasaporte p = new Pasaporte("12345", "2025-10-14", "foto.jpg", "jpg");
        Titular t = new Titular("Marcos Ríos", "12345678");

        p.setTitular(t);

        System.out.println("Titular del pasaporte: " + p.getTitular().getNombre());
        System.out.println("Número de pasaporte: " + t.getPasaporte().getNumero());
    }
}
