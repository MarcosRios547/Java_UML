public class Computadora {
    private String marca;
    private String numeroSerie;
    private PlacaMadre placa; 
    private Propietario propietario;

    public Computadora(String marca, String numeroSerie, String placaModelo, String placaChipset) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.placa = new PlacaMadre(placaModelo, placaChipset);
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
        if (propietario.getComputadora() != this) propietario.setComputadora(this);
    }

    public String getMarca() { return marca; }
    public String getNumeroSerie() { return numeroSerie; }
    public PlacaMadre getPlaca() { return placa; }
    public Propietario getPropietario() { return propietario; }
}