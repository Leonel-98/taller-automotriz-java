package com.mycompany.tallerautomotriz;

import java.util.Scanner;

public class SistemaTaller {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Lista listaGeneral = new Lista();
        Cola colaPendientes = new Cola();
        Pila historial = new Pila();

        int opcion;

        do {

            System.out.println("\n===== TALLER AUTOMOTRIZ =====");
            System.out.println("1. Registrar vehiculo");
            System.out.println("2. Ver vehiculos registrados");
            System.out.println("3. Ver pendientes");
            System.out.println("4. Procesar vehiculo");
            System.out.println("5. Ver historial");
            System.out.println("6. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Placa: ");
                    String placa = sc.nextLine();

                    System.out.print("Marca: ");
                    String marca = sc.nextLine();

                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();

                    System.out.print("Estado: ");
                    String estado = sc.nextLine();

                    Vehiculo v = new Vehiculo(placa, marca, modelo, estado);

                    listaGeneral.agregar(v);
                    colaPendientes.encolar(v);

                    System.out.println("Vehiculo registrado.");
                    break;

                case 2:

                    listaGeneral.mostrarAdelante();
                    break;

                case 3:

                    colaPendientes.mostrar();
                    break;

                case 4:

                    Vehiculo procesado =
                            (Vehiculo) colaPendientes.desencolar();

                    if (procesado != null) {

                        historial.apilar(procesado);

                        System.out.println("Vehiculo procesado.");
                    } else {

                        System.out.println("No hay pendientes.");
                    }

                    break;

                case 5:

                    historial.mostrar();
                    break;
            }

        } while (opcion != 6);

        System.out.println("Sistema finalizado.");
    }
}