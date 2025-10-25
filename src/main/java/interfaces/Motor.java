package interfaces;
/**
 * Autor: Bryan Palma
 * Fecha: 24/10/2025
 * Descripción: Se implementa la interface Motor
 */
/*
*Interfaz Motor
*Define el comportamiento de un motor.
* Será implementada por las clases que tengan motor.
*/
interface Motor {
    /**
     * Calcula las revoluciones del motor basado en la fuerza y el radio.
     [cite_start]* [cite: 19]
     * @param fuerza Parámetro que define la fuerza del motor.
     * @param radio Parámetro que define el radio del motor.
     * @return El cálculo de las revoluciones (fuerza * radio).
     */
    int calcularRevolucionesMotor(int fuerza, int radio);
}

