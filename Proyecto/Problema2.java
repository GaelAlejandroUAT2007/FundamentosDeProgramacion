import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Problema2 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] opciones = {"Productos", "Punto de Venta", "Inventario", "Ventas", "Salida"};
        int opcion;

        do {
            MostrarMenu(opciones);
            opcion = leerOpcion(br, 1, opciones.length);
            procesarOpcion(opcion);
        } while (opcion != 5);
    }

    public static void MostrarMenu(String opciones[]) {
        System.out.println("====================================");
        System.out.println("TIENDA DE ABARROTES LA PEQUEÑA");
        System.out.println("====================================");
        System.out.println();

        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
    }

    public static String leerTexto(BufferedReader br, String mensaje) throws IOException {
        System.out.print(mensaje);
        return br.readLine();
    }

    public static int leerOpcion(BufferedReader br, int min, int max) throws IOException {
        while (true) {
            String entrada = leerTexto(br, "Seleccione una opcion: ");

            if (entrada == null || entrada.trim().isEmpty()) {
                System.out.println("Error: La opcion no puede estar vacia.");
                continue;
            }

            try {
                int opcion = Integer.parseInt(entrada.trim());
                if (opcion < min || opcion > max) {
                    System.out.println("Error: Opcion fuera de rango (" + min + " - " + max + ").");
                } else {
                    return opcion;
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un numero valido.");
            }
        }
    }

    public static void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                System.out.println("Menu Productos");
                break;
            case 2:
                System.out.println("Menu Punto de Venta");
                break;
            case 3:
                System.out.println("Menu Inventario");
                break;
            case 4:
                System.out.println("Menu Ventas");
                break;
            case 5:
                System.out.println("Salida del Sistema");
                break;
        }
    }
}

