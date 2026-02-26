/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicio2;

/**
 *
 * @author hahnm
 */
public class Carro {
    String marca;
    String modelo;
    boolean ligado;

    void ligar() {
        ligado = true;
    }

    void desligar() {
        ligado = false;
    }

    void status() {
        if (ligado) {
            System.out.println("O carro está ligado.");
        } else {
            System.out.println("O carro está desligado.");
        }
    }
}