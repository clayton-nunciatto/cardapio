package org.pedidoRestaurante;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String[] cardapio = {"Almoço","Pizza","Refrigerante","Agua","Salada"};
        double [] valor = {30.9, 20.9, 5.5, 3.8, 9.9};
        double total = 0;
        String pedidos = "";
        int opcao;
        char continuar;

        do {
            System.out.println(" Cardápio ");
            for (int i = 0; i < cardapio.length; i++) {
                System.out.println((i+1) + " -- " + cardapio[i] + " -- valor -- " + valor[i]);
            }

            System.out.println("Escolha a opção de 1 a 5: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    total += valor[opcao - 1];
                    pedidos += cardapio[opcao - 1] + ", ";
                    System.out.println(" Você adicionou " + cardapio[opcao - 1]);
                    break;
                case 2:
                    total += valor[opcao - 1];
                    pedidos += cardapio[opcao - 1] + ", ";
                    System.out.println(" Você adicionou " + cardapio[opcao - 1]);
                    break;
                case 3:
                    total += valor[opcao - 1];
                    pedidos += cardapio[opcao - 1] + ", ";
                    System.out.println(" Você adicionou " + cardapio[opcao - 1]);
                    break;
                case 4:
                    total += valor[opcao - 1];
                    pedidos += cardapio[opcao - 1] + ", ";
                    System.out.println(" Você adicionou " + cardapio[opcao - 1]);
                    break;
                case 5:
                    total += valor[opcao - 1];
                    pedidos += cardapio[opcao - 1] + ", ";
                    System.out.println(" Você adicionou " + cardapio[opcao - 1]);
                    break;
                default:
                    System.out.println(" opção invalida");
            }
            System.out.println("Deseja pedir mais? (s/n): ");
            continuar = Character.toLowerCase(scanner.next().charAt(0));
            while (continuar != 's' && continuar != 'n') {
                System.out.println("Resposta inválida! Digite 's' ou 'n': ");
                continuar = Character.toLowerCase(scanner.next().charAt(0));

            }

        } while (continuar == 's');
        System.out.println("\n === Pedido Final ===");
        System.out.println("Itens: " + pedidos);
        System.out.println("Total: R$ " + total);

        scanner.close();

    }
}