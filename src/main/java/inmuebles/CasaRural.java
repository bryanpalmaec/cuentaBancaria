package inmuebles;

/*
================================================================================
 CLASE CONCRETA: CasaRural
================================================================================
* Hereda de Casa.
* Define atributos específicos: distancia a la capital y altitud.
* Tiene un valor por m2 fijo de 200.
*/
class CasaRural extends Casa {

    // Valor fijo por metro cuadrado para este tipo de inmueble
    private static final double VALOR_METRO_CUADRADO = 200;

    protected int distanciaCabecera;
    protected int altitud; // sobre el nivel del mar

    public CasaRural(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos, int distanciaCabecera, int altitud) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
        this.distanciaCabecera = distanciaCabecera;
        this.altitud = altitud;
        // Calcula el precio de venta usando su valor fijo
        calcularPrecioVenta(VALOR_METRO_CUADRADO);
    }

    /**
     * Implementación final de imprimir() para esta clase.
     */
    @Override
    public void imprimir() {
        System.out.println("\n--- Casa Rural ---");
        super.imprimir(); // Imprime datos de Casa
        System.out.println("  Distancia a Cabecera: " + this.distanciaCabecera + " km");
        System.out.println("  Altitud: " + this.altitud + " msnm");
    }
}