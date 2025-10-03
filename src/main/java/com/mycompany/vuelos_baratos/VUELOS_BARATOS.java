import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Vuelo {
    String origen;
    String destino;
    double precio;

    public Vuelo(String origen, String destino, double precio) {
        this.origen = origen;
        this.destino = destino;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Vuelo {" +
                "Origen='" + origen + '\'' +
                ", Destino='" + destino + '\'' +
                ", Precio= $" + precio +
                '}';
    }
}

public class VuelosBaratos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // "Base de datos ficticia" con lista de vuelos
        List<Vuelo> vuelos = new ArrayList<>();
        vuelos.add(new Vuelo("Quito", "Guayaquil", 80));
        vuelos.add(new Vuelo("Quito", "Cuenca", 60));
        vuelos.add(new Vuelo("Quito", "Manta", 100));
        vuelos.add(new Vuelo("Guayaquil", "Cuenca", 55));
        vuelos.add(new Vuelo("Guayaquil", "Quito", 75));
        vuelos.add(new Vuelo("Cuenca", "Quito", 65));
        vuelos.add(new Vuelo("Manta", "Quito", 95));

        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE VUELOS BARATOS ===");
            System.out.println("1. Mostrar todos los vuelos (Reportería)");
            System.out.println("2. Buscar vuelos por origen y destino");
            System.out.println("3. Encontrar vuelo más barato");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.println("\n--- Reportería: Lista de Vuelos ---");
                    for (Vuelo v : vuelos) {
                        System.out.println(v);
                    }
                    break;

                case 2:
                    System.out.print("Ingrese ciudad de origen: ");
                    String origen = sc.nextLine();
                    System.out.print("Ingrese ciudad de destino: ");
                    String destino = sc.nextLine();

                    System.out.println("\n--- Vuelos encontrados ---");
                    boolean encontrado = false;
                    for (Vuelo v : vuelos) {
                        if (v.origen.equalsIgnoreCase(origen) &&
                                v.destino.equalsIgnoreCase(destino)) {
                            System.out.println(v);
                            encontrado = true;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("No hay vuelos disponibles entre esas ciudades.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese ciudad de origen: ");
                    String origen2 = sc.nextLine();
                    System.out.print("Ingrese ciudad de destino: ");
                    String destino2 = sc.nextLine();

                    Vuelo vueloMasBarato = null;
                    for (Vuelo v : vuelos) {
                        if (v.origen.equalsIgnoreCase(origen2) &&
                                v.destino.equalsIgnoreCase(destino2)) {
                            if (vueloMasBarato == null || v.precio < vueloMasBarato.precio) {
                                vueloMasBarato = v;
                            }
                        }
                    }

                    if (vueloMasBarato != null) {
                        System.out.println("\nEl vuelo más barato es:");
                        System.out.println(vueloMasBarato);
                    } else {
                        System.out.println("No hay vuelos disponibles entre esas ciudades.");
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida, intente de nuevo.");
            }

        } while (opcion != 4);

        sc.close();
    }
}
