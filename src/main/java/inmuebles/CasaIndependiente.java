package inmuebles;

/*
================================================================================
 CLASE CONCRETA: CasaIndependiente
================================================================================
* Hereda de CasaUrbana.
* No añade nuevos atributos.
* Tiene un valor por m2 fijo de 400.
*/
class CasaIndependiente extends CasaUrbana {

    private static final double VALOR_METRO_CUADRADO = 400;

    public CasaIndependiente(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
        calcularPrecioVenta(VALOR_METRO_CUADRADO);
    }

    @Override
    public void imprimir() {
        System.out.println("\n--- Casa Independiente ---");
        super.imprimir(); // Imprime datos de CasaUrbana (que son los de Casa)
    }
}
