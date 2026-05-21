package Modelo;

public class Ave extends Especimen {
    private float envergaduraAlas;
    private String colorPlumaje;

    public Ave(int id, int edad, int altura, String especie, float envergaduraAlas, String colorPlumaje) {
        super(id, edad, altura, especie);
        this.envergaduraAlas = envergaduraAlas;
        this.colorPlumaje = colorPlumaje;
    }

    public float getEnvergaduraAlas() { return envergaduraAlas; }
    public String getColorPlumaje() { return colorPlumaje; }
}