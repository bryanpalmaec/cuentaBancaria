package inmuebles;

/*
================================================================================
 CLASE: Main
================================================================================
* Clase principal para probar el modelo.
* Crea una instancia de cada tipo de inmueble CONCRETO y
* llama a su método imprimir() para mostrar los resultados.
*/
public class Main {

    public static void main(String[] args) {

        System.out.println("======= PRUEBA DE INMUEBLES =======");

        // --- PRUEBA DE VIVIENDAS ---

        // 1. Casa Rural
        CasaRural miCasaRural = new CasaRural(101, 150, "Km 5 Vía a la Montaña", 3, 2, 1, 5, 2500);
        miCasaRural.imprimir();

        // 2. Casa en Conjunto Cerrado
        CasaConjuntoCerrado miCasaConjunto = new CasaConjuntoCerrado(201, 200, "Calle Falsa 123, Conjunto El Roble", 4, 3, 2, 150.0, true, true);
        miCasaConjunto.imprimir();

        // 3. Casa Independiente
        CasaIndependiente miCasaIndependiente = new CasaIndependiente(202, 220, "Avenida Siempre Viva 742", 5, 4, 2);
        miCasaIndependiente.imprimir();

        // 4. Apartamento Familiar
        ApartamentoFamiliar miAptoFamiliar = new ApartamentoFamiliar(301, 120, "Edificio El Sol, Apto 501", 3, 2, 80.0);
        miAptoFamiliar.imprimir();

        // 5. Apartaestudio
        Apartaestudio miApartaestudio = new Apartaestudio(302, 50, "Edificio Luna, Apto 1010", 1);
        miApartaestudio.imprimir();

        // --- PRUEBA DE LOCALES ---

        // 6. Local Comercial
        LocalComercial miLocalComercial = new LocalComercial(401, 80, "Centro Comercial El Gran Muro, Local 12", tipoLocalizacion.INTERNO, "El Gran Muro");
        miLocalComercial.imprimir();

        // 7. Oficina
        Oficina miOficina = new Oficina(402, 100, "Edificio Gubernamental, Piso 3", tipoLocalizacion.CALLE, true);
        miOficina.imprimir();

        System.out.println("\n=====================================");
    }
}
