package paqueteriaAndina;

// Archivo: SistemaPaqueteriaAndina.java
// Programa que simula el cálculo de tarifas de la empresa "Paquetería Andina".
// Implementa los principios de la Programación Orientada a Objetos: Encapsulamiento, Herencia y Polimorfismo.

import java.util.InputMismatchException;
import java.util.Scanner;

// ----------------------------------------------------------
// CLASE ABSTRACTA BASE: Paquete
// ----------------------------------------------------------
// Esta clase define los atributos y comportamientos comunes a todos los tipos de envíos.
// Al ser abstracta, no se puede instanciar directamente.
abstract class Paquete {
    // Atributos comunes con encapsulamiento (privados)
    private double peso;      // en kilogramos (kg)
    private double largo;     // en centímetros (cm)
    private double ancho;
    private double alto;
    private String contenido; // descripción del contenido

    // Constructor con validaciones
    public Paquete(double peso, double largo, double ancho, double alto, String contenido) {
        if (peso < 0.01 || peso > 50.0)
            throw new IllegalArgumentException("Peso fuera del rango permitido (0.01 - 50.0 kg).");
        if (largo < 1 || largo > 200 || ancho < 1 || ancho > 200 || alto < 1 || alto > 200)
            throw new IllegalArgumentException("Dimensiones fuera del rango permitido (1 - 200 cm).");
        if (contenido == null || contenido.trim().isEmpty())
            throw new IllegalArgumentException("El contenido no puede estar vacío.");

        this.peso = peso;
        this.largo = largo;
        this.ancho = ancho;
        this.alto = alto;
        this.contenido = contenido;
    }

    // Métodos Getters (lectura segura de atributos privados)
    public double getPeso() { return peso; }
    public double getLargo() { return largo; }
    public double getAncho() { return ancho; }
    public double getAlto() { return alto; }
    public String getContenido() { return contenido; }

    // Método opcional Setter con validación (ejemplo de encapsulamiento)
    public void setPeso(double peso) {
        if (peso < 0.01 || peso > 50.0)
            throw new IllegalArgumentException("Nuevo peso fuera del rango permitido (0.01 - 50.0 kg).");
        this.peso = peso;
    }

    // Método final (no puede ser sobrescrito) que calcula el volumen en litros
    public final double volumenLitros() {
        return (largo * ancho * alto) / 1000.0;
    }

    // Método protegido (solo visible para clases hijas)
    protected double recargoVolumetrico() {
        return (volumenLitros() > 100) ? 5.0 : 0.0;
    }

    // Método abstracto (cada subclase definirá su propia forma de calcular el costo)
    public abstract double calcularCosto();

    // Método común para mostrar información del paquete
    public String resumen() {
        return "Tipo: " + this.getClass().getSimpleName() +
                "\nContenido: " + contenido +
                "\nPeso: " + peso + " kg" +
                "\nVolumen: " + String.format("%.2f", volumenLitros()) + " L" +
                "\nCosto final: $" + String.format("%.2f", calcularCosto());
    }
}

// ----------------------------------------------------------
// SUBCLASE: PaqueteNacional
// ----------------------------------------------------------
// Representa envíos dentro del país.
class PaqueteNacional extends Paquete {
    private String zona; // "COSTA", "SIERRA", "ORIENTE", "GALAPAGOS"

    public PaqueteNacional(double peso, double largo, double ancho, double alto, String contenido, String zona) {
        super(peso, largo, ancho, alto, contenido);
        this.zona = zona.toUpperCase();
        if (!zonaValida(this.zona))
            throw new IllegalArgumentException("Zona no válida. Use COSTA, SIERRA, ORIENTE o GALAPAGOS.");
    }

    private boolean zonaValida(String z) {
        return z.equals("COSTA") || z.equals("SIERRA") || z.equals("ORIENTE") || z.equals("GALAPAGOS");
    }

    // Sobrescritura del método abstracto para calcular el costo
    @Override
    public double calcularCosto() {
        double costo = 3.00 + (1.20 * getPeso()); // tarifa base
        switch (zona) {
            case "ORIENTE": costo += 2.00; break;
            case "GALAPAGOS": costo += 6.00; break;
            default: break; // COSTA o SIERRA sin recargo
        }
        costo += recargoVolumetrico(); // aplica recargo si el volumen > 100L
        return costo;
    }
}

// ----------------------------------------------------------
// SUBCLASE: PaqueteInternacional
// ----------------------------------------------------------
// Representa envíos fuera del país.
class PaqueteInternacional extends Paquete {
    private String region; // "LATAM", "NORTH_AMERICA", "EUROPE", etc.

    public PaqueteInternacional(double peso, double largo, double ancho, double alto, String contenido, String region) {
        super(peso, largo, ancho, alto, contenido);
        if (peso > 30)
            throw new IllegalArgumentException("El peso máximo permitido para envíos internacionales es de 30 kg.");
        this.region = region.toUpperCase();
    }

    @Override
    public double calcularCosto() {
        double costo = 10.00 + (2.50 * getPeso()); // tarifa base

        // Arancel por tipo de contenido
        switch (getContenido().toUpperCase()) {
            case "DOCUMENTOS": costo += 0; break;
            case "ELECTRONICA": costo += 8; break;
            case "TEXTILES": costo += 4; break;
            default: costo += 6; break;
        }

        // Recargo por región
        switch (region) {
            case "LATAM": costo += 5; break;
            case "EUROPE":
            case "NORTH_AMERICA": costo += 8; break;
            default: costo += 12; break; // ASIA, AFRICA, OCEANIA
        }

        costo += recargoVolumetrico(); // sumar recargo si aplica
        return costo;
    }
}

// ----------------------------------------------------------
// CLASE PRINCIPAL: Main
// ----------------------------------------------------------
// Se encarga de ejecutar el programa y demostrar el polimorfismo y validaciones.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("=== Sistema de Paquetería Andina ===");

            // Crear 3 objetos de prueba
            System.out.println("\nCreando Paquete Nacional...");
            Paquete p1 = new PaqueteNacional(5, 30, 40, 20, "ROPA", "COSTA");

            System.out.println("\nCreando Paquete Nacional hacia Galápagos...");
            Paquete p2 = new PaqueteNacional(8, 50, 50, 40, "ELECTRONICA", "GALAPAGOS");

            System.out.println("\nCreando Paquete Internacional hacia Europa...");
            Paquete p3 = new PaqueteInternacional(10, 60, 60, 40, "DOCUMENTOS", "EUROPE");

            // Mostrar resumen de cada paquete (polimorfismo)
            System.out.println("\n--- Resúmenes ---");
            System.out.println(p1.resumen());
            System.out.println("\n" + p2.resumen());
            System.out.println("\n" + p3.resumen());

            // Intentar crear un paquete internacional inválido
            try {
                System.out.println("\nIntentando crear paquete internacional de 35 kg...");
                Paquete p4 = new PaqueteInternacional(35, 60, 60, 40, "ELECTRONICA", "LATAM");
            } catch (IllegalArgumentException e) {
                System.out.println("Error capturado: " + e.getMessage());
            }

            // Probar encapsulamiento con setter inválido
            try {
                System.out.println("\nIntentando asignar peso inválido al paquete nacional...");
                ((PaqueteNacional)p1).setPeso(60); // fuera de rango
            } catch (IllegalArgumentException e) {
                System.out.println("Error capturado: " + e.getMessage());
            }

        } catch (InputMismatchException e) {
            System.out.println("Error de entrada: dato no válido.");
        } finally {
            sc.close();
        }
    }
}

