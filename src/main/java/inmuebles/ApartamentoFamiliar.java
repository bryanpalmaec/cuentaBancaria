package inmuebles;

/*
================================================================================
 CLASE CONCRETA: ApartamentoFamiliar
================================================================================
* Hereda de Apartamento.
* Añade el valor de administración.
* Tiene un valor por m2 fijo de 300.
*/
class ApartamentoFamiliar extends Apartamento {

    private static final double VALOR_METRO_CUADRADO = 300;

    protected double valorAdministracion;

    public ApartamentoFamiliar(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, double valorAdministracion) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos);
        this.valorAdministracion = valorAdministracion;
        calcularPrecioVenta(VALOR_METRO_CUADRADO);
    }

    @Override
    public void imprimir() {
        System.out.println("\n--- Apartamento Familiar ---");
        super.imprimir(); // Imprime datos de Apartamento (que son los de InmuebleVivienda)
        System.out.println("  Valor Administración: $" + String.format("%.2f", this.valorAdministracion));
    }
}
