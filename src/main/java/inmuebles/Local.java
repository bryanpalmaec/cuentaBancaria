package inmuebles;

/*
================================================================================
 CLASE ABSTRACTA: Local
================================================================================
* Hereda de Inmueble (es la otra rama principal).
* Agrupa inmuebles que no son vivienda.
* Añade el atributo de localización.
*/
abstract class Local extends Inmueble {

    protected tipoLocalizacion localizacion;

    public Local(int identificadorInmobiliario, int area, String direccion, tipoLocalizacion localizacion) {
        super(identificadorInmobiliario, area, direccion);
        this.localizacion = localizacion;
    }

    @Override
    public void imprimir() {
        super.imprimir(); // Imprime datos base (ID, Area, Direccion, Precio)
        System.out.println("  Localización: " + this.localizacion);
    }
}
