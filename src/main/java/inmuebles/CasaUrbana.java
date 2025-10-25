package inmuebles;

/*
================================================================================
 CLASE ABSTRACTA: CasaUrbana
================================================================================
* Hereda de Casa.
* Agrupa a las casas que están en la ciudad.
* No añade atributos, solo sirve para clasificar (Conjunto o Independiente).
*/
abstract class CasaUrbana extends Casa {

    public CasaUrbana(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
    }
    // No necesita sobrescribir imprimir(), la clase Casa ya lo hace.
}
