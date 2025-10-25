package inmuebles;

/*
================================================================================
 CLASE ABSTRACTA: Apartamento
================================================================================
* Hereda de InmuebleVivienda.
* Agrupa a los tipos de apartamentos.
* Sirve para clasificar (Familiar o Apartaestudio).
*/
abstract class Apartamento extends InmuebleVivienda {

    public Apartamento(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos);
    }
    // No necesita sobrescribir imprimir(), InmuebleVivienda ya lo hace.
}