package Tipos;

// IMPORTANTE: Para comunicarse con el paquete Especimenes
import Especimenes.Especimen;

public class Mamifero extends Especimen {
    private int numCrias;

    public Mamifero(int id, int edad, int altura, String especie, int numCrias) {
        super(id, edad, altura, especie);
        this.numCrias = numCrias;
    }

    public int getNumCrias() {
        return numCrias;
    }
}