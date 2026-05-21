package Especimenes;

public abstract class Especimen {
    private int id;
    private int edad;
    private int altura;
    private String especie;

    public Especimen(int id, int edad, int altura, String especie) {
        this.id = id;
        this.edad = edad;
        this.altura = altura;
        this.especie = especie;
    }

    // Métodos Getter públicos
    public int getId() { return id; }
    public int getEdad() { return edad; }
    public int getAltura() { return altura; }
    public String getEspecie() { return especie; }
}