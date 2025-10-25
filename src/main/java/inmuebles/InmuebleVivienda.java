package inmuebles;

/*
================================================================================
 CLASE ABSTRACTA: InmuebleVivienda
================================================================================
* Hereda de Inmueble.
* Agrupa los inmuebles destinados a vivienda (Casas y Apartamentos).
* Añade atributos de habitaciones y baños.
*/
abstract class InmuebleVivienda extends Inmueble {

    protected int numeroHabitaciones;
    protected int numeroBanos;

    public InmuebleVivienda(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos) {
        super(identificadorInmobiliario, area, direccion); // Llama al constructor del padre
        this.numeroHabitaciones = numeroHabitaciones;
        this.numeroBanos = numeroBanos;
    }

    /**
     * Sobrescribe imprimir() para añadir los datos de vivienda.
     */
    @Override
    public void imprimir() {
        super.imprimir(); // Imprime datos base (ID, Area, Direccion, Precio)
        System.out.println("  Habitaciones: " + this.numeroHabitaciones);
        System.out.println("  Baños: " + this.numeroBanos);
    }
}
