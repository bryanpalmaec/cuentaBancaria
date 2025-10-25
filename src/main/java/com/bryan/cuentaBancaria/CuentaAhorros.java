package com.bryan.cuentaBancaria;
/**
 * Autor: Bryan Palma
 * Fecha: 24/10/2025
 * Descripción: Se implementa la clase CuentaAhorros, donde se hace referencia a la clase
 * padre que es Cuenta, se realiza la activación de la cuenta, se tiene métodos para depositar
 * retirar e imprimir la información
 */

// Clase CuentaAhorros (hereda de Cuenta)
class CuentaAhorros extends Cuenta {
    private boolean activa;

    // Constructor de la clase CuentaAhorros que recibe saldo y tasa anual
    public CuentaAhorros(float saldo, float tasaAnual) {
        super(saldo, tasaAnual);
        if(saldo >= 10){
            this.activa = true;
        }
        else {
            this.activa = false;
        }
    }

    @Override
    // Sobrescribir método consignar para verificar si la cuenta está activa
    public void consignar(float cantidad) {
        if (activa) {
            super.consignar(cantidad);
        } else {
            System.out.println("No se puede consignar. Cuenta de ahorros inactiva");
        }
    }

    @Override 
    // Sobrescribir método retirar para verificar si la cuenta está activa
    public void retirar(float cantidad) {
        if (activa) {
            super.retirar(cantidad);
        } else {
            System.out.println("No se puede retirar. Cuenta de ahorros inactiva");
        }
    }

    @Override
    public void extractoMensual() {
        // Calcular comisión por retiros adicionales
        if (numeroRetiros > 4) {
            comisionMensual = (numeroRetiros - 4) * 1000; 
        }

        super.extractoMensual();

        // Verificar si la cuenta sigue activa
        activa = saldo >= 10000; // $10,000 equivalente a $10
        System.out.println("Estado de la cuenta: " + (activa ? "ACTIVA" : "INACTIVA"));
    }

    // Método imprimir específico para CuentaAhorros
    public void imprimir() {
        System.out.println("\n=== CUENTA DE AHORROS ===");
        System.out.println("Saldo: $" + saldo);
        System.out.println("Comisión mensual: $" + comisionMensual);
        System.out.println("Total transacciones: " + (numeroConsignaciones + numeroRetiros));
        System.out.println("Estado: " + (activa ? "ACTIVA" : "INACTIVA"));
    }
}