package interfaces;
/**
 * Autor: Bryan Palma
 * Fecha: 24/10/2025
 * Descripción: Se implementa la clase Terrestre
 */
/*
================================================================================
 CLASE: Terrestre
================================================================================
* Representa un vehículo terrestre.
* Hereda de Vehiculo.
* Implementa la interfaz Motor.
*/
class Terrestre extends Vehiculo implements Motor {

    // Atributos propios de Terrestre
    private int cantidadLlantas;
    private String uso; // (militar o civil)

    /**
     * Constructor de la clase Terrestre.
     */
    public Terrestre(int velocidadActual, int velocidadMaxima, int cantidadLlantas, String uso) {
        // Llama al constructor de la clase padre (Vehiculo)
        super(velocidadActual, velocidadMaxima);
        this.cantidadLlantas = cantidadLlantas;
        this.uso = uso;
    }

    // --- Implementación de Métodos Abstractos de Vehiculo ---

    @Override
    public void acelerar(int velocidad) {
        int nuevaVelocidad = this.velocidadActual + velocidad;
        // La velocidad no puede superar la máxima
        if (nuevaVelocidad > this.velocidadMaxima) {
            this.velocidadActual = this.velocidadMaxima;
            System.out.println("!Velocidad máxima (" + this.velocidadMaxima + " km/h) alcanzada!");
        } else {
            this.velocidadActual = nuevaVelocidad;
            System.out.println("Acelerando. Nueva velocidad: " + this.velocidadActual + " km/h");
        }
    }

    @Override
    public void frenar(int velocidad) {
        int nuevaVelocidad = this.velocidadActual - velocidad;
        // La velocidad no puede ser negativa
        if (nuevaVelocidad < 0) {
            this.velocidadActual = 0;
            System.out.println("!El vehículo se ha detenido (0 km/h)!");
        } else {
            this.velocidadActual = nuevaVelocidad;
            System.out.println("Frenando. Nueva velocidad: " + this.velocidadActual + " km/h");
        }
    }

    // --- Implementación de Método de Interfaz Motor ---

    @Override
    public int calcularRevolucionesMotor(int fuerza, int radio) {
        // El cálculo es la multiplicación de la fuerza por el radio
        return fuerza * radio;
    }

    // Sobrescribimos imprimir() para mostrar también los datos propios
    @Override
    public void imprimir() {
        System.out.println("--- DATOS CAMIONETA (TERRESTRE) ---");
        super.imprimir(); // Llama al método imprimir() de Vehiculo
        System.out.println("  Cantidad de Llantas: " + this.cantidadLlantas);
        System.out.println("  Uso: " + this.uso);
    }
}