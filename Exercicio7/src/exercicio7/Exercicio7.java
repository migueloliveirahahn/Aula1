/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercicio7;

import java.util.Scanner;

/**
 *
 * @author hahnm
 */
public class Exercicio7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        Funcionario f = new Funcionario();

        System.out.print("Nome: ");
        f.nome = sc.nextLine();

        System.out.print("Salário: ");
        f.salario = sc.nextDouble();

        System.out.print("Percentual de aumento: ");
        double perc = sc.nextDouble();

        f.aumentarSalario(perc);
        f.mostrarDados();

        sc.close();
    }
    
}
