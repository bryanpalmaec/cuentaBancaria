package inmuebles;

/*
================================================================================
 CLASE CONCRETA: Apartaestudio
================================================================================
* Hereda de Apartamento.
* Tiene la restricción de tener una sola habitación.
* Tiene un valor por m2 fijo de 200.
*/
class Apartaestudio extends Apartamento {

    private static final double VALOR_METRO_CUADRADO = 200;

    /**
     * Constructor de Apartaestudio.
     * Recibe los datos pero pasa '1' como número de habitaciones
     * al constructor padre, cumpliendo la restricción.
     */
    public Apartaestudio(int identificadorInmobiliario, int area, String direccion, int numeroBanos) {
        // Se pasa '1' (una sola habitación) al constructor de Apartamento
        super(identificadorInmobiliario, area, direccion, 1, numeroBanos);
        calcularPrecioVenta(VALOR_METRO_CUADRADO);
    }

    @Override
    public void imprimir() {
        System.out.println("\n--- Apartaestudio ---");
        super.imprimir(); // Imprime datos de Apartamento (que son los de InmuebleVivienda)
    }
}

/*
================================================================================
 ENUM: tipoLocalizacion
================================================================================
* Define los tipos de localización que puede tener un Local.
*/
enum tipoLocalizacion {
    INTERNO,
    CALLE
}