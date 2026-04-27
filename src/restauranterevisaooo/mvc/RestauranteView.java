package restauranterevisaooo.mvc;

import restauranterevisaooo.Pedido;
import restauranterevisaooo.Produto;

import java.util.List;
import java.util.Scanner;

public class RestauranteView {
    private final Scanner scanner = new Scanner(System.in);

    public void mostrarIntroducao() {
        System.out.println("=== SISTEMA RESTAURANTE - REVISÃO OOP ===");
        System.out.println("Bem-vindo ao restaurante! Este programa demonstra conceitos de OOP em Java.");
    }

    public void mostrarMenu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. Exibir Cardápio");
        System.out.println("2. Criar Novo Pedido");
        System.out.println("3. Exibir Pedidos");
        System.out.println("4. Demonstração de Conceitos");
        System.out.println("5. Sair");
    }

    public int lerOpcao() {
        System.out.print("Escolha uma opção: ");
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    public String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    public int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }

    public void mostrarCardapio(List<Produto> cardapio) {
        System.out.println("=== CARDÁPIO ===");
        if (cardapio.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (Produto produto : cardapio) {
            produto.exibirDetalhes();
        }
    }

    public void mostrarPedidos(List<Pedido> pedidos) {
        System.out.println("=== PEDIDOS ===");
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido registrado.");
            return;
        }
        for (Pedido pedido : pedidos) {
            System.out.println(pedido);
        }
    }

    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }
}