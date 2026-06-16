
package com.mycompany.jframemultiplicar.utils;

import java.util.ArrayList;


public class TablaMultiplicar {
    private int numero;

    public TablaMultiplicar() {
    }

    public TablaMultiplicar(int numero) {
        this.numero = numero;
    }
    
    public ArrayList<String> calcularTabla() {
        ArrayList<String> lista = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            lista.add(numero + " X " + i + " = " + resultado);
        }
        return lista;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }
}
