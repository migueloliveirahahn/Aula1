/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicio7;

/**
 *
 * @author hahnm
 */
public class Funcionario {
    String nome;
    double salario;

    void aumentarSalario(double percentual) {
        salario += salario * (percentual / 100);
    }

    void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Salário: R$ " + salario);
    }
}
