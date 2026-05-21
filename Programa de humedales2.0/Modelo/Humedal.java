package Modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Humedal {
    private String nombre;
    private Ubicacion ubicacion;
    private List<Especimen> especimenes;
    private float area;
    public String En_recuperacion, Recuperacion_hidraulica, Recuperado, En_conservacion;

    public Humedal(String nombre, Ubicacion ubicacion, float area, String en_recuperacion, String Recuperacion_hidraulica, String Recuperado, String En_conservacion) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.area = area;
        this.especimenes = new ArrayList<>();
        this.En_recuperacion = en_recuperacion;
        this.Recuperacion_hidraulica = Recuperacion_hidraulica;
        this.Recuperado = Recuperado;
        this.En_conservacion = En_conservacion;
    }
   //metodos get para visualizacion de datos publica
   public String getNombre() {return nombre;}
   public Ubicacion getUbicacion() {return ubicacion;}
   public float getArea() {return area;}
   public List<Especimen> getespecimenes() {return especimenes;}


    public void agregarEspecimen(Especimen e) {
        this.especimenes.add(e);
    }

    // 1. MÉTODO PARA LISTAR TODOS LOS ANIMALES
    public void listarAnimales() {
        System.out.println("\n=== LISTADO DE FAUNA - HUMEDAL: " + nombre.toUpperCase() + " ===");
        if (especimenes.isEmpty()) {
            System.out.println("No hay especímenes registrados.");
            return;
        }
        for (Especimen e : especimenes) {
            // Imprime los datos básicos (usa los getters de tu clase Especimen)
            System.out.println("ID: " + e.getId() + " | Especie: " + e.getEspecie() + 
                               " | Edad: " + e.getEdad() + " años");
        }
    }

    // 2. MÉTODO PARA CONTAR Y AGRUPAR POR ESPECIE
    public void contarYAgruparEspecies() {
        // Usamos un Map donde la clave es el nombre de la especie y el valor es la cantidad
        Map<String, Integer> conteoEspecies = new HashMap<>();

        for (Especimen e : especimenes) {
            String esp = e.getEspecie();
            conteoEspecies.put(esp, conteoEspecies.getOrDefault(esp, 0) + 1);
        }

        System.out.println("\n=== RESUMEN DE GRUPOS POR ESPECIE ===");
        System.out.println("Total de animales registrados: " + especimenes.size());
        
        conteoEspecies.forEach((especie, total) -> {
            System.out.println("- " + especie + ": " + total + " individuos");
        });
    }
}