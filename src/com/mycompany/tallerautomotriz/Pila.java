package com.mycompany.tallerautomotriz;

public class Pila {

    private Nodo cima;

    public Pila() {
        cima = null;
    }

    public void apilar(Object dato) {

        Nodo nuevo = new Nodo(dato);

        nuevo.siguiente = cima;
        cima = nuevo;
    }

    public Object desapilar() {

        if (cima == null) {
            return null;
        }

        Object dato = cima.dato;
        cima = cima.siguiente;

        return dato;
    }

    public void mostrar() {

        Nodo actual = cima;

        while (actual != null) {
            System.out.println(actual.dato);
            actual = actual.siguiente;
        }
    }
}