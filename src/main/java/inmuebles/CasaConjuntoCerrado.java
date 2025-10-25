package inmuebles;

/*
================================================================================
 CLASE CONCRETA: CasaConjuntoCerrado
================================================================================
* Hereda de CasaUrbana.
* Añade atributos de administración y áreas comunes.
* Tiene un valor por m2 fijo de 350.
*/
class CasaConjuntoCerrado extends CasaUrbana {

    private static final double VALOR_METRO_CUADRADO = 350;

    protected double valorAdministracion;
    protected boolean tienePiscina;
    protected boolean tieneCamposDeportivos;

    public CasaConjuntoCerrado(int identificadorInmobiliario, int area, String direccion, int numeroHabitaciones, int numeroBanos, int numeroPisos, double valorAdministracion, boolean tienePiscina, boolean tieneCamposDeportivos) {
        super(identificadorInmobiliario, area, direccion, numeroHabitaciones, numeroBanos, numeroPisos);
        this.valorAdministracion = valorAdministracion;
        this.tienePiscina = tienePiscina;
        this.tieneCamposDeportivos = tieneCamposDeportivos;
        calcularPrecioVenta(VALOR_METRO_CUADRADO);
    }

    @Override
    public void imprimir() {
        System.out.println("\n--- Casa en Conjunto Cerrado ---");
        super.imprimir(); // Imprime datos de CasaUrbana (que son los de Casa)
        System.out.println("  Valor Administración: $" + String.format("%.2f", this.valorAdministracion));
        System.out.println("  Tiene Piscina: " + (this.tienePiscina ? "Sí" : "No"));
        System.out.println("  Tiene Campos Deportivos: " + (this.tieneCamposDeportivos ? "Sí" : "No"));
    }
}
