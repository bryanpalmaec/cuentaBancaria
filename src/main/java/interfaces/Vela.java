package interfaces;
/**
 * Autor: Bryan Palma
 * Fecha: 24/10/2025
 * Descripción: Se implementa la interface Vela
 */
/*
 INTERFAZ: Vela
Define el comportamiento de una vela.
* Será implementada por las clases que usen velas.
*/
interface Vela {
    /**
     * Recomienda una acción basada en la velocidad del viento.
     * @param velocidadViento La velocidad actual del viento en km/h.
     */
    void recomendarVelocidad(int velocidadViento);
}