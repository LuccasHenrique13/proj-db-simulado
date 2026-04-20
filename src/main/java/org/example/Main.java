package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BancoComIndiceSimulado banco = new BancoComIndiceSimulado();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        
        while (opcao != 0) {
            System.out.println("\nMenu");
            System.out.println("1 - Listar");
            System.out.println("2 - Buscar");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();

                if (opcao == 1) {
                    banco.listarProdutos();
                } else if (opcao == 2) {
                    System.out.print("Digite o código do produto para buscar: ");
                    if (scanner.hasNextInt()) {
                        int codigoBusca = scanner.nextInt();
                        Produto produto = banco.buscaProdutoPorCodigo(codigoBusca);

                       
                        System.out.println("\n--- Resultado da ;Busca ---");
                        if (produto != null) {
                            System.out.println("Produto encontrado: " + produto);
                        } else {
                            System.out.println("Produto não encontrado.");
                        }
                    } else {
                        System.out.println("Por favor, digite um código numérico válido.");
                        scanner.next(); 
                    }
                } else if (opcao == 0) {
                    System.out.println("Saindo do sistema...");
                } else {
                    System.out.println("Opção inválida. Tente novamente.");
                }
            } else {
                System.out.println("Entrada inválida. Digite um número correspondente ao menu.");
                scanner.next(); 
            }
        }
        scanner.close();
    }
}