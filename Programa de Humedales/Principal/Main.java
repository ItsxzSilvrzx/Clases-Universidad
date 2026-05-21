package Principal;
import Tipos.Ave;
import Tipos.Mamifero;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {

        public static void main(String[] args) {
                // Asegúrate de que el nombre coincida exactamente con tu archivo
                String nombreArchivo = "Humedal corte 2/informacion_humedales_cali.csv";

                System.out.println("=== CARGANDO DATOS DE HUMEDALES ===");

                List<Humedal> listaHumedales = cargarHumedalesDesdeCSV(nombreArchivo);

                if (listaHumedales.isEmpty()) {
                        System.out.println(
                                        "No se encontraron datos. Verifica que el archivo esté en la carpeta correcta.");
                } else {
                        for (Humedal h : listaHumedales) {
                                System.out.println("\n-------------------------------------------------");
                                System.out.println("HUMEDAL: " + h.getNombre());
                                h.listarAnimales();
                                h.contarYAgruparEspecies();
                        }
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

                                // Extraemos los datos según las columnas del CSV
                                String nombreH = datos[0];
                                String barrio = datos[1];
                                String direccion = datos[2];
                                float area = Float.parseFloat(datos[3].replace(",", "."));
                                String especieNombre = datos[4];
                                String tipo = datos[5];
                                int edad = Integer.parseInt(datos[6]);
                                int altura = Integer.parseInt(datos[7]);

                                // Buscamos si el humedal ya existe en nuestra lista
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

                                // Añadimos el animal correspondiente
                                if (tipo.equalsIgnoreCase("Mamifero")) {
                                        actual.agregarEspecimen(new Mamifero(0, edad, altura, especieNombre, 0));
                                } else {
                                        // SOLUCIÓN: Agregamos el sexto parámetro (un String al final)
                                  actual.agregarEspecimen(new Ave(0, edad, altura, especieNombre, 0.0f, "No especificado"));
                                }
                        }
                } catch (IOException e) {
                        System.err.println("Error: No se pudo abrir el archivo. " + e.getMessage());
                } catch (Exception e) {
                        System.err.println("Error procesando los datos: " + e.getMessage());
                }

                return humedalesCargados;
        }
}