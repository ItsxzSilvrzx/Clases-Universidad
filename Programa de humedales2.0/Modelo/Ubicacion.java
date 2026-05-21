package Modelo;

public class Ubicacion {
    String Nombre_del_barrio, Direccion;

    public Ubicacion(String nombre_del_barrio, String direccion) {
        this.Nombre_del_barrio = nombre_del_barrio;
        this.Direccion = direccion;
    }

    // AGREGA ESTOS MÉTODOS GETTER
    public String getDireccion() {
        return Direccion;
    }

    public String getNombre_del_barrio() {
        return Nombre_del_barrio;
    }
}