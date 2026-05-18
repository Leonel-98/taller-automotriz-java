package com.mycompany.tallerautomotriz;

public class Lista {

    private Nodo cabeza;

    public Lista() {
        cabeza = null;
    }

    public void agregar(Object dato) {

        Nodo nuevo = new Nodo(dato);

        if (cabeza == null) {

            cabeza = nuevo;

        } else {

            Nodo actual = cabeza;

            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }

            actual.siguiente = nuevo;
        }
    }

    public void mostrarAdelante() {

        Nodo actual = cabeza;

        while (actual != null) {

            System.out.println(actual.dato);

            actual = actual.siguiente;
        }
    }
}