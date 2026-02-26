/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicio8;

/**
 *
 * @author hahnm
 */
public class itemCantina {
    String nome;
    double preco;
    int quantidade;

    void vender(int qtd) {
        if (qtd <= quantidade) {
            quantidade -= qtd;
            System.out.println("Venda realizada de " + qtd + " unidade(s).");
        } else {
            System.out.println("Estoque insuficiente.");
        }
    }

    void mostrarDados() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Estoque: " + quantidade);
        System.out.println("---------------------");
    }
}
