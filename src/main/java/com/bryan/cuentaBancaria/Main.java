package com.bryan.cuentaBancaria;
/**
 * Autor: Bryan Palma
 * Fecha: 24/10/2025
 * Descripción: La clase Main contiene el método main para ejecutar el programa
 * y permite al usuario interactuar con las clases CuentaAhorros y CuentaCorriente.
 * Se proporciona un menú para seleccionar el tipo de cuenta y realizar operaciones
 * como depositar, retirar, generar extracto mensual e imprimir información de la cuenta.
 */
import java.util.Scanner;

// Clase principal con método main
public class Main {
    public static void main(String[] args) {
        // Crear un objeto Scanner para leer la entrada del usuario
        Scanner scanner = new Scanner(System.in);
        // Variables para las opciones del menú y datos de la cuenta
        int opcionPrincipal, opcionSecundaria;
        // Variables para saldo y tasa anual
        float saldo, tasaAnual;
        Cuenta cuenta = null;

        System.out.println("=== SISTEMA BANCARIO ===");

        do {
            // Menú principal
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Cuenta de ahorros");
            System.out.println("2. Cuenta corriente");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcionPrincipal = scanner.nextInt();

            if (opcionPrincipal == 3) {
                System.out.println("¡Gracias por usar el sistema bancario!");
                break;
            }

            if (opcionPrincipal != 1 && opcionPrincipal != 2) {
                System.out.println("Opción inválida. Intente nuevamente.");
                continue;
            }

            // Ingreso de datos de la cuenta
            System.out.println("\n---INGRESO DE DATOS---");
            System.out.print("Ingrese el saldo inicial: ");
            saldo = scanner.nextFloat();
            System.out.print("Ingrese la tasa anual (%): ");
            tasaAnual = scanner.nextFloat();

            // Crear la cuenta según la opción seleccionada
            if (opcionPrincipal == 1) {
                cuenta = new CuentaAhorros(saldo, tasaAnual);
                System.out.println("✓ Cuenta de ahorros creada exitosamente");
            } else {
                cuenta = new CuentaCorriente(saldo, tasaAnual);
                System.out.println("✓ Cuenta corriente creada exitosamente");
            }

            // Menú de operaciones
            do {
                System.out.println("\n=== MENÚ DE OPERACIONES ===");
                System.out.println("1. Depositar");
                System.out.println("2. Retirar");
                System.out.println("3. Extracto Mensual");
                System.out.println("4. Imprimir información");
                System.out.println("5. Volver al menú principal");
                System.out.print("Seleccione una opción: ");
                opcionSecundaria = scanner.nextInt();

                switch (opcionSecundaria) {
                    case 1: // Depositar
                        System.out.print("Ingrese la cantidad a depositar: ");
                        float deposito = scanner.nextFloat();
                        cuenta.consignar(deposito);
                        break;

                    case 2: // Retirar
                        System.out.print("Ingrese la cantidad a retirar: ");
                        float retiro = scanner.nextFloat();
                        cuenta.retirar(retiro);
                        break;

                    case 3: // Extracto Mensual
                        System.out.println("\n--- EXTRACTO MENSUAL ---");
                        cuenta.extractoMensual();
                        break;

                    case 4: // Imprimir
                        if (cuenta instanceof CuentaAhorros) {
                            ((CuentaAhorros) cuenta).imprimir();
                        } else if (cuenta instanceof CuentaCorriente) {
                            ((CuentaCorriente) cuenta).imprimir();
                        } else {
                            cuenta.imprimir();
                        }
                        break;

                    case 5: // Volver al menú principal
                        System.out.println("Volviendo al menú principal...");
                        break;

                    default:
                        System.out.println("Opción inválida. Intente nuevamente.");
                }

            } while (opcionSecundaria != 5);

        } while (opcionPrincipal != 3);

        scanner.close();
    }
}
