/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicio6;

/**
 *
 * @author hahnm
 */
public class Celular {
    String marca;
    int bateria;
    boolean ligado;

    void ligar() {
        if (bateria > 0) {
            ligado = true;
            System.out.println("Celular ligado.");
        } else {
            System.out.println("Sem bateria.");
        }
    }

    void desligar() {
        ligado = false;
        System.out.println("Celular desligado.");
    }

    void usarBateria(int consumo) {
        if (ligado) {
            if (bateria - consumo >= 0) {
                bateria -= consumo;
                System.out.println("Bateria restante: " + bateria + "%");
            } else {
                bateria = 0;
                System.out.println("Bateria acabou.");
            }
        } else {
            System.out.println("Celular desligado.");
        }
    }

    void status() {
        System.out.println("Ligado: " + ligado + " | Bateria: " + bateria + "%");
    }

}
