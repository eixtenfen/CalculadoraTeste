package Aula2;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Principal {

    static Scanner scan = new Scanner(System.in);
    static ArrayList<Vendas> vendas = new ArrayList<>();
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    static int quantidadeTemp;
    static double valorTemp;

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        System.out.println("Escolha uma opção abaixo");
        System.out.println("1 - Preço Total");
        System.out.println("2 - Troco");
        System.out.println("3 - Registrar venda");
        System.out.println("4 - Consultar vendas por data");
        System.out.println("5 - Sair");

        int escolha = scan.nextInt();

        switch (escolha) {
        case 1:
            calculoPT();
            break;
        case 2:
            troco();
            break;
        case 3:
            registroDeVenda();
            break;
        case 4:
            consultarVendasPorData();
            break;
        case 5:
            System.out.println("Saindo do sistema.");
            return;
        default:
            System.out.println("Opção inválida!!");
        }

        System.out.println();
        menu();
    }

    public static void calculoPT() {
        System.out.println("Quantas unidades voce deseja?");
        quantidadeTemp = scan.nextInt();

        if (quantidadeTemp <= 0) {
            System.out.println("Número inválido!");
            return;
        }

        System.out.println("Valor da unidade:");
        valorTemp = scan.nextDouble();

        if (valorTemp <= 0) {
            System.out.println("Valor inválido!");
            return;
        }

        double valorBruto = quantidadeTemp * valorTemp;
        double desconto = (quantidadeTemp > 10) ? valorBruto * 0.05 : 0;
        double total = valorBruto - desconto;

        System.out.println("VALOR TOTAL: " + total);
    }

    public static void registroDeVenda() {
        if (quantidadeTemp == 0) {
            System.out.println("Faça um cálculo primeiro!");
            return;
        }

        scan.nextLine();
        System.out.println("Data da venda (dd/MM/yyyy):");
        String dataStr = scan.nextLine();

        LocalDate data;

        try {
            data = LocalDate.parse(dataStr, formatter);
        } catch (Exception e) {
            System.out.println("Data inválida!");
            return;
        }

        Vendas venda = new Vendas(quantidadeTemp, valorTemp, data);
        vendas.add(venda);

        System.out.println("Venda registrada com sucesso!");
    }

    public static void consultarVendasPorData() {
        if (vendas.isEmpty()) {
            System.out.println("Nenhuma venda registrada!");
            return;
        }

        scan.nextLine();
        System.out.println("Digite a data (dd/MM/yyyy):");
        String dataStr = scan.nextLine();

        LocalDate data;

        try {
            data = LocalDate.parse(dataStr, formatter);
        } catch (Exception e) {
            System.out.println("Data inválida!");
            return;
        }

        boolean encontrou = false;

        for (Vendas v : vendas) {
            if (v.getData().equals(data)) {
                v.mostrarVenda();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhuma venda encontrada nessa data!");
        }
    }

    public static void troco() {
        if (quantidadeTemp == 0) {
            System.out.println("Faça um cálculo primeiro!");
            return;
        }

        double valorBruto = quantidadeTemp * valorTemp;
        double desconto = (quantidadeTemp > 10) ? valorBruto * 0.05 : 0;
        double total = valorBruto - desconto;

        System.out.println("Valor recebido:");
        double recebido = scan.nextDouble();

        if (recebido < total) {
            System.out.println("Falta dinheiro!");
        } else {
            System.out.println("Troco: " + (recebido - total));
        }
    }
}