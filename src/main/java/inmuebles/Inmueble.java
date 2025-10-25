package inmuebles;

/*
================================================================================
 CLASE BASE ABSTRACTA: Inmueble
================================================================================
* Es la clase padre de toda la jerarquía.
* Define los atributos comunes: identificador, área y dirección.
* Declara el método para imprimir y un método para calcular el precio
* de venta, que será usado por las subclases.
*/
public abstract class Inmueble {

    // Atributos protegidos para que las clases hijas puedan acceder
    protected int identificadorInmobiliario;
    protected int area; // en metros cuadrados
    protected String direccion;
    protected double precioVenta;

    /**
     * Constructor de la clase base Inmueble.
     */
    public Inmueble(int identificadorInmobiliario, int area, String direccion) {
        this.identificadorInmobiliario = identificadorInmobiliario;
        this.area = area;
        this.direccion = direccion;
    }

    /**
     * Calcula el precio de venta del inmueble basado en el área y un valor
     * específico por metro cuadrado (definido por cada subclase).
     * @param valorMetroCuadrado El precio por m2 de este tipo de inmueble.
     */
    public void calcularPrecioVenta(double valorMetroCuadrado) {
        this.precioVenta = this.area * valorMetroCuadrado;
    }

    /**
     * Método base para imprimir los datos comunes del inmueble.
     * Las clases hijas lo sobrescribirán para añadir su información específica.
     */
    public void imprimir() {
        System.out.println("  Identificador: " + this.identificadorInmobiliario);
        System.out.println("  Área: " + this.area + " m2");
        System.out.println("  Dirección: " + this.direccion);
        System.out.println("  Precio de Venta: $" + String.format("%.2f", this.precioVenta));
    }
}
