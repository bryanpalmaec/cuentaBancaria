package inmuebles;

/*
================================================================================
 CLASE CONCRETA: Oficina
================================================================================
* Hereda de Local.
* Añade el atributo booleano 'esGobierno'.
* Tiene un valor por m2 fijo de 450.
*/
class Oficina extends Local {

    private static final double VALOR_METRO_CUADRADO = 450;

    protected boolean esGobierno;

    public Oficina(int identificadorInmobiliario, int area, String direccion, tipoLocalizacion localizacion, boolean esGobierno) {
        super(identificadorInmobiliario, area, direccion, localizacion);
        this.esGobierno = esGobierno;
        calcularPrecioVenta(VALOR_METRO_CUADRADO);
    }

    @Override
    public void imprimir() {
        System.out.println("\n--- Oficina ---");
        super.imprimir(); // Imprime datos de Local
        System.out.println("  Es del Gobierno: " + (this.esGobierno ? "Sí" : "No"));
    }
}
