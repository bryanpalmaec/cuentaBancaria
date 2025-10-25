package inmuebles;

/*
================================================================================
 CLASE ABSTRACTA: Casa
================================================================================
* Hereda de InmuebleVivienda.
* Agrupa los tipos de casas.
* Añade el atributo de número de pisos.
*/
abstract class Casa extends InmuebleVivienda {

    protected int numeroPisos;

    public Casa(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos);
        this.numeroPisos = numeroPisos;
    }

    /**
     * Sobrescribe imprimir() para añadir el número de pisos.
     */
    @Override
    public void imprimir() {
        super.imprimir(); // Imprime datos de InmuebleVivienda
        System.out.println("  Número de Pisos: " + this.numeroPisos);
    }
}