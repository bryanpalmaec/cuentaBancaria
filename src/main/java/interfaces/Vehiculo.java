package interfaces;
/**
 * Autor: Bryan Palma
 * Fecha: 24/10/2025
 * Descripción: Se implementa la clase Vehiculo
 */
/*
================================================================================
 CLASE ABSTRACTA: Vehiculo
================================================================================
* Es la plantilla base para todos los vehículos.
* No se pueden crear objetos directamente de esta clase.
* Define los atributos y métodos comunes.
*/
abstract class Vehiculo {

    // Atributos comunes
    protected int velocidadActual;
    protected int velocidadMaxima;

    /**
     * Constructor de la clase Vehiculo.
     * @param velocidadActual Velocidad inicial del vehículo.
     * @param velocidadMaxima Velocidad máxima permitida.
     */
    public Vehiculo(int velocidadActual, int velocidadMaxima) {
        this.velocidadActual = velocidadActual;
        this.velocidadMaxima = velocidadMaxima;
    }

    // --- MÉTODOS ABSTRACTOS ---
    // Estos métodos deben ser implementados (sobrescritos)
    // por cualquier clase que herede de Vehiculo.

    /**
     * Método abstracto para incrementar la velocidad.
     * La lógica específica la define la subclase.
     * @param velocidad Cantidad a acelerar.
     */
    public abstract void acelerar(int velocidad);

    /**
     * Método abstracto para disminuir la velocidad.
     * La lógica específica la define la subclase.
     * @param velocidad Cantidad a frenar.
     */
    public abstract void frenar(int velocidad);

    // --- MÉTODO CONCRETO ---

    /**
     * Muestra en pantalla la velocidad actual y máxima del vehículo.
     */
    public void imprimir() {
        System.out.println("  Velocidad Actual: " + this.velocidadActual + " km/h");
        System.out.println("  Velocidad Máxima: " + this.velocidadMaxima + " km/h");
    }
}