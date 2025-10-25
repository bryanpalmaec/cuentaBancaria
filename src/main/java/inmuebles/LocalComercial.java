package inmuebles;

/*
================================================================================
 CLASE CONCRETA: LocalComercial
================================================================================
* Hereda de Local.
* Añade el atributo centro comercial.
* Tiene un valor por m2 fijo de 400.
*/
class LocalComercial extends Local {

    private static final double VALOR_METRO_CUADRADO = 400;

    protected String centroComercial;

    public LocalComercial(int identificadorInmobiliario, int area, String direccion, tipoLocalizacion localizacion, String centroComercial) {
        super(identificadorInmobiliario, area, direccion, localizacion);
        this.centroComercial = centroComercial;
        calcularPrecioVenta(VALOR_METRO_CUADRADO);
    }

    @Override
    public void imprimir() {
        System.out.println("\n--- Local Comercial ---");
        super.imprimir(); // Imprime datos de Local
        System.out.println("  Centro Comercial: " + this.centroComercial);
    }
}
