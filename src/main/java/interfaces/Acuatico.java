package interfaces;
/**
 * Autor: Bryan Palma
 * Fecha: 24/10/2025
 * Descripción: Se implementa la clase Acuatico
 */
/*
================================================================================
 CLASE: Acuatico
================================================================================
* Representa un vehículo acuático.
* Hereda de Vehiculo.
* Implementa Vela (y Motor, según el código de ejemplo).
* Nota: El documento dice que Acuatico implementa Vela y Terrestre implementa Motor,
* pero la clase Acuatico en la imagen también implementa Motor.
* Seguiré el ejemplo de la imagen (Acuatico implementa ambas).
*/
class Acuatico extends Vehiculo implements Motor, Vela {

    // Atributos propios de Acuatico
    private String tipo; // (de superficie o submarino)
    private int capacidadPasajeros;

    /**
     * Constructor de la clase Acuatico.
     */
    public Acuatico(int velocidadActual, int velocidadMaxima, String tipo, int capacidadPasajeros) {
        // Llama al constructor de la clase padre (Vehiculo)
        super(velocidadActual, velocidadMaxima);
        this.tipo = tipo;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    // --- Implementación de Métodos Abstractos de Vehiculo ---

    @Override
    public void acelerar(int velocidad) {
        int nuevaVelocidad = this.velocidadActual + velocidad;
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

    // --- Implementación de Método de Interfaz Vela ---

    @Override
    public void recomendarVelocidad(int velocidadViento) {
        // Si la velocidad del viento es > 80, se recomienda no navegar.
        if (velocidadViento > 80) {
            System.out.println("!ALERTA: Viento muy alto (" + velocidadViento + " km/h). Se recomienda no salir a navegar!");
        } else {
            System.out.println("Viento (" + velocidadViento + " km/h) en condiciones aceptables. ¡Buen viaje!");
        }
    }

    // Sobrescribimos imprimir() para mostrar también los datos propios
    @Override
    public void imprimir() {
        System.out.println("--- DATOS MOTO ACUÁTICA (ACUATICO) ---");
        super.imprimir(); // Llama al método imprimir() de Vehiculo
        System.out.println("  Tipo: " + this.tipo);
        System.out.println("  Capacidad: " + this.capacidadPasajeros + " pasajeros");
    }
}
