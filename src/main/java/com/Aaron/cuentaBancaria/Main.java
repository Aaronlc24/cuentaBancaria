package com.Aaron.cuentaBancaria;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("==================================");
        System.out.println("     SISTEMA DE CUENTA BANCARIA   ");
        System.out.println("==================================");
        System.out.println("Seleccione el tipo de cuenta:");
        System.out.println("1. Cuenta de Ahorro");
        System.out.println("2. Cuenta Corriente");
        System.out.print("Opción: ");
        int opcion = Integer.parseInt(br.readLine());

        float saldo, tasaAnual, cantidadDepositar, cantidadRetirar;

        System.out.print("\nIngrese el saldo inicial: ");
        saldo = Float.parseFloat(br.readLine());
        System.out.print("Ingrese la tasa anual: ");
        tasaAnual = Float.parseFloat(br.readLine());

        if (opcion == 1) {
            // --- Cuenta de Ahorro ---
            CuentaAhorro cuentaAhorro = new CuentaAhorro(saldo, tasaAnual);

            System.out.print("Ingrese la cantidad a depositar: ");
            cantidadDepositar = Float.parseFloat(br.readLine());
            cuentaAhorro.depositar(cantidadDepositar);

            System.out.print("Ingrese la cantidad a retirar: ");
            cantidadRetirar = Float.parseFloat(br.readLine());
            cuentaAhorro.retirar(cantidadRetirar);

            cuentaAhorro.extractoMensual();
            cuentaAhorro.imprimir();

        } else if (opcion == 2) {
            // --- Cuenta Corriente ---
            CuentaCorriente cuentaCorriente = new CuentaCorriente(saldo, tasaAnual);

            System.out.print("Ingrese la cantidad a depositar: ");
            cantidadDepositar = Float.parseFloat(br.readLine());
            cuentaCorriente.depositar(cantidadDepositar);

            System.out.print("Ingrese la cantidad a retirar: ");
            cantidadRetirar = Float.parseFloat(br.readLine());
            cuentaCorriente.retirar(cantidadRetirar);

            cuentaCorriente.extractoMensual();
            cuentaCorriente.imprimir();

        } else {
            System.out.println("Opción no válida. Intente nuevamente.");
        }

        System.out.println("\nGracias por usar el sistema bancario de Aaron");
    }
}

