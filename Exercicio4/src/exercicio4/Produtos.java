/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicio4;

/**
 *
 * @author hahnm
 */
public class Produtos {
    String nome;
    double preco;
    int quantidadeEstoque;

    void vender(int quantidade) {
        if (quantidade <= quantidadeEstoque) {
            quantidadeEstoque -= quantidade;
            System.out.println("Venda realizada.");
        } else {
            System.out.println("Estoque insuficiente.");
        }
    }

    void repor(int quantidade) {
        quantidadeEstoque += quantidade;
    }

    void mostrarEstoque() {
        System.out.println("Estoque atual: " + quantidadeEstoque);
    }
}
