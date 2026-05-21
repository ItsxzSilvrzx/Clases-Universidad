package Modelo;

public class Arbol extends Especimen {
    private String color;
    private String fruta;
    private boolean comestible;
    private boolean produceFrutos;

    // Constructor corregido mapeando los atributos heredados de Especimen
    public Arbol(int id, int edad, int altura, String especie, String color, String fruta, boolean comestible, boolean produceFrutos) {
        super(id, edad, altura, especie);
        this.color = color;
        this.fruta = fruta;
        this.comestible = comestible;
        this.produceFrutos = produceFrutos;
    }

    public String getColor() { return color; }
    public String getFrutos() { return fruta; }
    public boolean getComestible() { return comestible; }
    public boolean getProduceFrutos() { return produceFrutos; }
}