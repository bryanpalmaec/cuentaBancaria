package com.bryan.cuentaBancaria;
/**
 * Autor: Bryan Palma
 * Fecha: 24/10/2025
 * Descripción: Se implementa la clase Cuenta que es la clase padre, se hace la lectura de los
 * parametros de saldo e interes anual, se tiene los métodos de depositar, retirar y el
 * cálculo del interés y consignaciones correspondientes.
 */
// Clase principal Cuenta que recibe dos parametros, saldo y tasa anual.
class Cuenta {
    // Definición de atributos de caracter protegido
    // Parametro saldo de tipo float
    protected float saldo;
    // Parametro numeroConsignaciones de tipo entero
    protected int numeroConsignaciones = 0;
    // Parametro numeroRetiros de tipo entero
    protected int numeroRetiros = 0;
    // Parametro tasaAnual de tipo float
    protected float tasaAnual;
    // Parametro comisionMensual de tipo float
    protected float comisionMensual = 0;

    // Constructor de la clase Cuenta 
    public Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }

    // Consignar dinero recibe como argmento la cantidad a consignar
    public void consignar(float cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            numeroConsignaciones++;
            System.out.println("Consignación exitosa: $" + cantidad);
        } else {
            System.out.println("La cantidad a consignar debe ser positiva");
        }
    }

    // Retirar dinero recibe como argumento la cantidad a retirar
    public void retirar(float cantidad) {
        if (cantidad > 0) {
            if (cantidad <= saldo) {
                saldo -= cantidad;
                numeroRetiros++;
                System.out.println("Retiro exitoso: $" + cantidad);
            } else {
                System.out.println("Fondos insuficientes. Saldo actual: $" + saldo);
            }
        } else {
            System.out.println("La cantidad a retirar debe ser positiva");
        }
    }

    // Calcular interés mensual usando la tasa anual
    public void calcularInteres() {
        float interesMensual = saldo * (tasaAnual / 12 / 100);
        saldo += interesMensual;
        System.out.println("Interés mensual aplicado: $" + interesMensual);
    }

    // Generar extracto mensual 
    public void extractoMensual() {
        saldo -= comisionMensual;
        calcularInteres();
        System.out.println("Comisión mensual aplicada: $" + comisionMensual);
    }

    // Imprimir información
    public void imprimir() {
        System.out.println("Saldo: $" + saldo);
        System.out.println("Número de consignaciones: " + numeroConsignaciones);
        System.out.println("Número de retiros: " + numeroRetiros);
        System.out.println("Tasa anual: " + tasaAnual + "%");
        System.out.println("Comisión mensual: $" + comisionMensual);
    }
}

