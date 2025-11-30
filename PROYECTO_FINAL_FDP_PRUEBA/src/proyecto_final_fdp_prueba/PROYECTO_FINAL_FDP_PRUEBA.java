package proyecto_final_fdp_prueba;
import java.util.Scanner;
public class PROYECTO_FINAL_FDP_PRUEBA {
    final static String USU = "Admin";
    final static String PWD = "12345";

    static int[] año = new int[50];
    static String[] marca = new String[50];
    static String[] modelo = new String[50];
    static boolean[] daños = new boolean[50];
    static double[] precio = new double[50];
    static int total = 0;
    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE VENTA ===");
            System.out.println("1. Administrador");
            System.out.println("2. Comprar vehículo");
            System.out.println("3. Salir");
            opcion = captu.nextInt();
            switch (opcion) {
                case 1:
                    menuAdministrador();
                    break;
                case 2:
                    procesoCompra();
                    break;
                case 3:
                    System.out.println("Gracias por usar el sistema");
                    break;
                default:
                    System.out.println("Opción inválida, intenta nuevamente");
            }
        } while (opcion != 3);
    }
    public static void menuAdministrador() {
        Scanner captu = new Scanner(System.in);
        for (int intento = 1; intento <= 4; intento++) {
            System.out.print("Usuario: ");
            String usuario = captu.nextLine();
            System.out.print("Contraseña: ");
            String contraseña = captu.nextLine();
            if (usuario.equals(USU) && contraseña.equals(PWD)) {
                int opcion;
                do {
                    System.out.println("\n=== MENÚ ADMIN ===");
                    System.out.println("1. Inventario");
                    System.out.println("2. Agregar vehículo");
                    System.out.println("3. Volver");
                    opcion = captu.nextInt();
                    switch (opcion) {
                        case 1:
                            mostrarInventario();
                            break;
                        case 2:
                            agregarVehiculo();
                            break;
                        case 3:
                            System.out.println("Regresando...");
                            break;
                        default:
                            System.out.println("Opción inválida");
                    }
                } while (opcion != 3);
                return;
            } else {
                System.out.println("Datos incorrectos");
                System.out.println("Intentos restantes: " + (4 - intento));
            }
        }
        System.out.println("ACCESO DENEGADO");
    }
static void procesoCompra() {
    Scanner in = new Scanner(System.in);
    if (total == 0) {
        System.out.println("No hay vehículos disponibles.");
        return;
    }
    mostrarInventario();
    System.out.print("Ingrese el ID del vehículo que quiere comprar: ");
    int id = in.nextInt();
    if (id < 0 || id >= total) {
        System.out.println("ID inválido.");
        return;
    }
    System.out.println("\n=== DATOS DEL VEHÍCULO ===");
    System.out.println("Marca: " + marca[id]);
    System.out.println("Modelo: " + modelo[id]);
    System.out.println("Año: " + año[id]);
    System.out.println("Precio: $" + precio[id]);
    System.out.println("\n¿Confirmar compra?");
    System.out.println("1) Sí");
    System.out.println("2) No");
    int opcion = in.nextInt();
    if (opcion != 1) {
        System.out.println("Compra cancelada.");
        return;
    }
    for (int i = id; i < total - 1; i++) {
        año[i] = año[i + 1];
        marca[i] = marca[i + 1];
        modelo[i] = modelo[i + 1];
        daños[i] = daños[i + 1];
        precio[i] = precio[i + 1];
    }
    total--;
    System.out.println("\n COMPRA REALIZADA EXITOSAMENTE");
    System.out.println("Gracias por su compra.");
}
    static void agregarVehiculo() {
        Scanner in = new Scanner(System.in);
        if (total >= 50) {
            System.out.println("Inventario lleno.");
            return;
        }
        System.out.print("Año: ");
        año[total] = in.nextInt();
        in.nextLine();
        System.out.print("Marca: ");
        marca[total] = in.nextLine();
        System.out.print("Modelo: ");
        modelo[total] = in.nextLine();
        System.out.print("¿Daños? (true/false): ");
        daños[total] = in.nextBoolean();
        System.out.print("Precio: ");
        precio[total] = in.nextDouble();
        total++;
        System.out.println("✅ Vehículo agregado");
    }
    static void mostrarInventario() {
        if (total == 0) {
            System.out.println("Inventario vacío");
            return;
        }
        for (int i = 0; i < total; i++) {
            System.out.println("\nID: " + i);
            System.out.println("Año: " + año[i]);
            System.out.println("Marca: " + marca[i]);
            System.out.println("Modelo: " + modelo[i]);
            System.out.println("Daños: " + daños[i]);
            System.out.println("Precio: $" + precio[i]);
        }
    }
}
