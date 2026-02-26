/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicio3;

/**
 *
 * @author hahnm
 */
public class Exercicio3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         contaBancaria conta = new contaBancaria();
        conta.titular = "Ana";
        conta.depositar(1000);
        conta.sacar(300);
        conta.mostrarSaldo();
    }
    
}
