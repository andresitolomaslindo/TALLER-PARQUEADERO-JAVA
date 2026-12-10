import java.util.Scanner;

public class PARQUEADERO {

    static String[][] mapa = new String[5][5];
    static String[] placas = new String[25];
    static String[] tipos = new String[25];
    static int totalRegistrados = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        inicializarParqueadero();
        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE GESTIÓN DE PARQUEADERO ===");
            System.out.println("1. Registrar vehículo y asignar espacio");
            System.out.println("2. Mostrar mapa del parqueadero");
            System.out.println("3. Consultar espacios libres y ocupados");
            System.out.println("4. Salir y ver resumen final");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    registrarYAsignar();
                    break;
                case 2:
                    mostrarMapa();
                    break;
                case 3:
                    consultarEspacios();
                    break;
                case 4:
                    contarVehiculosPorTipo();
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 4);
    }

    public static void inicializarParqueadero() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                mapa[i][j] = "L";
            }
        }
    }

    // ESTUDIANTE 1: Registro y asignación
    public static void registrarYAsignar() {
        if (totalRegistrados >= 25) {
            System.out.println("¡El parqueadero está completamente lleno!");
            return;
        }

        System.out.print("Ingrese la placa del vehículo: ");
        String placa = sc.nextLine().toUpperCase();

        System.out.print("Ingrese el tipo de vehículo (A = Automóvil / M = Motocicleta): ");
        String tipo = sc.nextLine().toUpperCase();

        if (!tipo.equals("A") && !tipo.equals("M")) {
            System.out.println("Tipo inválido. Debe ingresar 'A' o 'M'.");
            return;
        }

        System.out.print("Ingrese la fila (0 a 4): ");
        int fila = sc.nextInt();
        System.out.print("Ingrese la columna (0 a 4): ");
        int columna = sc.nextInt();
        sc.nextLine();

        if (fila < 0 || fila >= 5 || columna < 0 || columna >= 5) {
            System.out.println("Coordenadas fuera de rango (deben ser entre 0 y 4).");
            return;
        }

        if (mapa[fila][columna].equals("L")) {
            mapa[fila][columna] = tipo;
            placas[totalRegistrados] = placa;
            tipos[totalRegistrados] = tipo;
            totalRegistrados++;
            System.out.println("Vehículo [" + placa + "] asignado con éxito en [" + fila + "][" + columna + "].");
        } else {
            System.out.println("Ese espacio ya está ocupado por un vehículo (" + mapa[fila][columna] + ").");
        }
    }

    // ESTUDIANTE 2: Mostrar mapa del parqueadero
    public static void mostrarMapa() {
        System.out.println("\n--- MAPA DEL PARQUEADERO (5x5) ---");
        System.out.println("    0   1   2   3   4");
        for (int i = 0; i < 5; i++) {
            System.out.print(i + " | ");
            for (int j = 0; j < 5; j++) {
                System.out.print(mapa[i][j] + "   ");
            }
            System.out.println();
        }
        System.out.println("Leyenda: L = Libre | A = Automóvil | M = Motocicleta");
    }

    // ESTUDIANTE 2: Consulta de espacios libres y ocupados
    public static void consultarEspacios() {
        int libres = 0;
        int ocupados = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (mapa[i][j].equals("L")) {
                    libres++;
                } else {
                    ocupados++;
                }
            }
        }
        System.out.println("\n--- ESTADO DE ESPACIOS ---");
        System.out.println("Espacios Libres: " + libres);
        System.out.println("Espacios Ocupados: " + ocupados);
    }

    // INTEGRACIÓN FINAL: Conteo de vehículos por tipo al salir
    public static void contarVehiculosPorTipo() {
        int autos = 0;
        int motos = 0;

        for (int i = 0; i < totalRegistrados; i++) {
            if (tipos[i].equals("A")) {
                autos++;
            } else if (tipos[i].equals("M")) {
                motos++;
            }
        }

        System.out.println("\n=== RESUMEN FINAL DE VEHÍCULOS INGRESADOS ===");
        System.out.println("Total Automóviles (A): " + autos);
        System.out.println("Total Motocicletas (M): " + motos);
        System.out.println("Total Vehículos: " + totalRegistrados);
    }
}
