package Modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        String nombreArchivoInput = "Humedal corte 2/informacion_humedales_cali.csv";
        String nombreArchivoOutput = "Humedal corte 2/reporte_humedales_actualizado.csv";

        System.out.println("=== CARGANDO DATOS DE HUMEDALES ===");
        List<Humedal> listaHumedales = cargarHumedalesDesdeCSV(nombreArchivoInput);

        if (listaHumedales.isEmpty()) {
            System.out.println("No se encontraron datos. Verifica la ruta del archivo.");
        } else {
            for (Humedal h : listaHumedales) {
                System.out.println("\n------------------------------------------------");
                System.out.println("HUMEDAL: " + h.getNombre());
                h.listarAnimales();
                h.contaryAgruparEspecies();
            }
            
            // Lógica para GUARDAR los datos procesados en un nuevo archivo plano
            System.out.println("\n=== GUARDANDO DATOS ACTUALIZADOS ===");
            guardarHumedalesACSV(listaHumedales, nombreArchivoOutput);
        }
    }

    public static List<Humedal> cargarHumedalesDesdeCSV(String nombreArchivo) {
        List<Humedal> humedalesCargados = new ArrayList<>();
        String linea;

        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            // Saltamos la primera línea (encabezado)
            br.readLine();

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length < 8) continue; // Validación de seguridad por si faltan columnas

                // Extraemos los datos según las columnas del CSV
                String nombreH = datos[0];
                String barrio = datos[1];
                String direccion = datos[2];
                float area = Float.parseFloat(datos[3].replace(",", "."));
                String especieNombre = datos[4];
                String tipo = datos[5]; // Mamifero, Ave, Arbol, etc.
                int edad = Integer.parseInt(datos[6]);
                int altura = Integer.parseInt(datos[7]);

                // Buscamos si el humedal ya existe en la lista
                Humedal actual = null;
                for (Humedal h : humedalesCargados) {
                    if (h.getNombre().equalsIgnoreCase(nombreH)) {
                        actual = h;
                        break;
                    }
                }

                // Si no existe, lo creamos
                if (actual == null) {
                    actual = new Humedal(nombreH, new Ubicacion(barrio, direccion), area,
                            "Cargado", "Cargado", "Cargado", "Cargado");
                    humedalesCargados.add(actual);
                }

                // Generamos un ID autoincremental basado en la cantidad de especímenes actuales
                int nuevoId = actual.getEspecimenes().size() + 1;

                // Añadimos el objeto específico según su tipo
                if (tipo.equalsIgnoreCase("Mamifero")) {
                    // Si tienes una columna extra para crías la mapeas, si no, se inicializa por defecto
                    actual.agregarEspecimen(new Mamifero(nuevoId, edad, altura, especieNombre, 0));
                } else if (tipo.equalsIgnoreCase("Ave")) {
                    actual.agregarEspecimen(new Ave(nuevoId, edad, altura, especieNombre, 0.0f, "No especificado"));
                } else if (tipo.equalsIgnoreCase("Arbol")) {
                    actual.agregarEspecimen(new Arbol(nuevoId, edad, altura, especieNombre, "Verde", "Ninguna", false, false));
                } else {
                    System.out.println("Tipo de espécimen desconocido: " + tipo);
                }
            }
        } catch (IOException e) {
            System.err.println("Error: No se pudo abrir el archivo. " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error procesando los datos: " + e.getMessage());
        }

        return humedalesCargados;
    }

    // NUEVO MÉTODO: Guarda la información actual de los humedales en un archivo plano CSV
    public static void guardarHumedalesACSV(List<Humedal> listaHumedales, String nombreArchivo) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))) {
            // Escribimos el encabezado del archivo CSV
            bw.write("Humedal;Barrio;Direccion;Area;Especie;Tipo;Edad;Altura");
            bw.newLine();

            for (Humedal h : listaHumedales) {
                for (Especimen e : h.getEspecimenes()) {
                    String tipo = e.getClass().getSimpleName(); // Obtiene "Mamifero", "Ave" o "Arbol" automatically
                    
                    String linea = String.format("%s;%s;%s;%.2f;%s;%s;%d;%d",
                            h.getNombre(),
                            h.getUbicacion().getNombre_del_barrio(),
                            h.getUbicacion().getDireccion(),
                            h.getArea(),
                            e.getEspecie(),
                            tipo,
                            e.getEdad(),
                            e.getAltura()
                    );
                    bw.write(linea);
                    bw.newLine();
                }
            }
            System.out.println("¡Datos guardados exitosamente en: " + nombreArchivo + "!");
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo CSV: " + e.getMessage());
        }
    }
}