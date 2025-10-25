package com.bryan.cuentaBancaria;
/**
 * Autor: Bryan Palma
 * Fecha: 24/10/2025
 * Descripción: Se implementa la clase CuentaCorriente, donde se hace referencia a la clase
 * padre que es Cuenta, se maneja el sobregiro en los métodos retirar y consign
 * y se tiene un método para imprimir la información de la cuenta.
 */
// Clase CuentaCorriente (hereda de Cuenta)
class CuentaCorriente extends Cuenta {
    // Parametro sobregiro de tipo float
    private float sobregiro;

    // Constructor de la clase CuentaCorriente que recibe saldo y tasa anual
    public CuentaCorriente(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
        this.sobregiro = 0;
    }

    @Override
    // Sobrescribir método retirar para manejar sobregiros
    public void retirar(float cantidad) {
        if (cantidad > 0) {
            float saldoNecesario = cantidad - saldo;
            if (saldoNecesario <= 0) {
                // Hay suficiente saldo
                saldo -= cantidad;
            } else {
                // Se necesita sobregiro
                saldo = 0;
                sobregiro += saldoNecesario;
            }
            numeroRetiros++;
            System.out.println("Retiro exitoso: $" + cantidad + " | Sobregiro: $" + sobregiro);
        }
    }

    @Override
    // Sobrescribir método consignar para manejar sobregiros
    public void consignar(float cantidad) {
        if (cantidad > 0) {
            if (sobregiro > 0) {
                // Primero se paga el sobregiro
                if (cantidad <= sobregiro) {
                    sobregiro -= cantidad;
                } else {
                    // Sobregiro pagado completamente, el resto va al saldo
                    saldo += (cantidad - sobregiro);
                    sobregiro = 0;
                }
            } else {
                // No hay sobregiro, va directo al saldo
                saldo += cantidad;
            }
            numeroConsignaciones++;
            System.out.println("Consignación exitosa: $" + cantidad + " | Sobregiro restante: $" + sobregiro);
        }
    }

    @Override
    // Sobrescribir método extractoMensual para incluir sobregiro
    public void extractoMensual() {
        super.extractoMensual();
    }

    // Método imprimir específico para CuentaCorriente
    public void imprimir() {
        System.out.println("\nCUENTA CORRIENTE");
        System.out.println("Saldo: $" + saldo);
        System.out.println("Comisión mensual: $" + comisionMensual);
        System.out.println("Total transacciones: " + (numeroConsignaciones + numeroRetiros));
        System.out.println("Sobregiro: $" + sobregiro);
    }
}
