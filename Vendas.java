package Aula2;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Vendas{

	private int quantidade;
	private double valorBruto;
	private double desconto;
	private double total;
	private LocalDate data;

	public Vendas(int quantidade, double valorUnitario, LocalDate data) {
		this.quantidade = quantidade;
		this.valorBruto = quantidade * valorUnitario;

		if (quantidade > 10) {
			this.desconto = valorBruto * 0.05;
		} else {
			this.desconto = 0;
		}

		this.total = valorBruto - desconto;
		this.data = data;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public LocalDate getData() {
		return data;
	}

	public void mostrarVenda() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		System.out.println("Data: " + data.format(formatter));
		System.out.println("Quantidade: " + quantidade);
		System.out.println("Valor bruto: " + valorBruto);
		System.out.println("Desconto: " + desconto);
		System.out.println("Total: " + total);
		System.out.println("----------------------");
	}
}


