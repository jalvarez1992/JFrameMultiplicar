package com.mycompany.jframemultiplicar;

import com.mycompany.jframemultiplicar.views.Inicio;

public class Principal {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new Inicio().setVisible(true);
        });
    }
}
