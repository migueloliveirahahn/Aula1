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
public class Exercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Carro c1 = new Carro();
        c1.marca = "Toyota";
        c1.modelo = "Corolla";

        c1.status();
        c1.ligar();
        c1.status();
    }
    
}
