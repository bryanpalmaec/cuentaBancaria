package interfaces;
import java.util.InputMismatchException;
import java.util.Scanner;
/**
 * Autor: Bryan Palma
 * Fecha: 24/10/2025
 * Descripción: Se implementa la clase Main
 */
/*
================================================================================
 CLASE: Main
================================================================================
* Clase principal que ejecuta el programa.
* Contiene el menú para ingresar datos por teclado y probar los objetos
* "camioneta" y "moto acuática".
*/
public class Main {

    // Scanner global para leer la entrada del usuario
    private static Scanner scanner = new Scanner(System.in);

    // Variables para almacenar los vehículos creados
    private static Terrestre camioneta = null;
    private static Acuatico motoAcuatica = null;

    public static void main(String[] args) {
        int opcion = 0;

        while (opcion != 9) {
            mostrarMenuPrincipal();
            opcion = leerEntero("Elija una opción: ");

            switch (opcion) {
                case 1:
                    crearCamioneta();
                    break;
                case 2:
                    crearMotoAcuatica();
                    break;
                case 3:
                    probarCamioneta();
                    break;
                case 4:
                    probarMotoAcuatica();
                    break;
                case 9:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
                    break;
            }
        }
        scanner.close();
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n========= MENÚ PRINCIPAL =========");
        System.out.println("1. Crear Camioneta (Terrestre)");
        System.out.println("2. Crear Moto Acuática (Acuatico)");
        System.out.println("3. Probar Camioneta");
        System.out.println("4. Probar Moto Acuática");
        System.out.println("9. Salir");
        System.out.println("==================================");
    }

    // --- Métodos para crear vehículos ---

    private static void crearCamioneta() {
        System.out.println("\n--- 1. Creando Camioneta ---");
        int va = leerEntero("Ingrese Velocidad Actual (km/h): ");
        int vmx = leerEntero("Ingrese Velocidad Máxima (km/h): ");
        int llantas = leerEntero("Ingrese Cantidad de Llantas: ");
        String uso = leerTexto("Ingrese Uso (civil/militar): ");

        camioneta = new Terrestre(va, vmx, llantas, uso);
        System.out.println("¡Camioneta creada con éxito!");
        camioneta.imprimir();
    }

    private static void crearMotoAcuatica() {
        System.out.println("\n--- 2. Creando Moto Acuática ---");
        int va = leerEntero("Ingrese Velocidad Actual (km/h): ");
        int vmx = leerEntero("Ingrese Velocidad Máxima (km/h): ");
        int cap = leerEntero("Ingrese Capacidad de Pasajeros: ");
        String tipo = leerTexto("Ingrese Tipo (superficie/submarino): ");

        motoAcuatica = new Acuatico(va, vmx, tipo, cap);
        System.out.println("¡Moto Acuática creada con éxito!");
        motoAcuatica.imprimir();
    }

    // --- Métodos para probar vehículos ---

    private static void probarCamioneta() {
        if (camioneta == null) {
            System.out.println("Primero debe crear la Camioneta (Opción 1).");
            return;
        }

        int opcion = 0;
        while (opcion != 9) {
            System.out.println("\n--- 3. Probando Camioneta ---");
            camioneta.imprimir();
            System.out.println("\n1. Acelerar");
            System.out.println("2. Frenar");
            System.out.println("3. Calcular Revoluciones Motor");
            System.out.println("9. Volver al menú principal");

            opcion = leerEntero("Elija una acción: ");

            switch (opcion) {
                case 1:
                    camioneta.acelerar(leerEntero("Cantidad a acelerar (km/h): "));
                    break;
                case 2:
                    camioneta.frenar(leerEntero("Cantidad a frenar (km/h): "));
                    break;
                case 3:
                    int f = leerEntero("Fuerza del motor: ");
                    int r = leerEntero("Radio del motor: ");
                    System.out.println("Revoluciones calculadas: " + camioneta.calcularRevolucionesMotor(f, r));
                    break;
                case 9:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Acción no válida.");
            }
        }
    }

    private static void probarMotoAcuatica() {
        if (motoAcuatica == null) {
            System.out.println("Primero debe crear la Moto Acuática (Opción 2).");
            return;
        }

        int opcion = 0;
        while (opcion != 9) {
            System.out.println("\n--- 4. Probando Moto Acuática ---");
            motoAcuatica.imprimir();
            System.out.println("\n1. Acelerar");
            System.out.println("2. Frenar");
            System.out.println("3. Calcular Revoluciones Motor");
            System.out.println("4. Recomendar Velocidad (Vela)");
            System.out.println("9. Volver al menú principal");

            opcion = leerEntero("Elija una acción: ");

            switch (opcion) {
                case 1:
                    motoAcuatica.acelerar(leerEntero("Cantidad a acelerar (km/h): "));
                    break;
                case 2:
                    motoAcuatica.frenar(leerEntero("Cantidad a frenar (km/h): "));
                    break;
                case 3:
                    int f = leerEntero("Fuerza del motor: ");
                    int r = leerEntero("Radio del motor: ");
                    System.out.println("Revoluciones calculadas: " + motoAcuatica.calcularRevolucionesMotor(f, r));
                    break;
                case 4:
                    motoAcuatica.recomendarVelocidad(leerEntero("Velocidad actual del viento (km/h): "));
                    break;
                case 9:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Acción no válida.");
            }
        }
    }

    // --- Métodos de utilidad para leer datos ---

    /** Lee un número entero del teclado con validación. */
    private static int leerEntero(String mensaje) {
        int numero = 0;
        boolean entradaValida = false;
        while (!entradaValida) {
            try {
                System.out.print(mensaje);
                numero = scanner.nextInt();
                entradaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Ingrese un número entero.");
                scanner.next(); // Descarta la entrada incorrecta
            }
        }
        scanner.nextLine(); // Limpia el buffer (consume el \n)
        return numero;
    }

    /** Lee un texto (String) del teclado. */
    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }
}
