package sistemabancario;
import java.util.Scanner;


import java.util.Locale;

public class Main {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in);

		int opcao = 0;
		double saldo = 0.00;
		double saque;
		double deposito;
	
		System.out.println("Seja bem vindo(a) ao Sistema Bancario!!");

		while (opcao != 4) {

			System.out.println("----------------------------------------");
			System.out.println("Selecione a opção desejada: ");
			System.out.println("----------------------------------------");
			System.out.println("1 - Saldo");
			System.out.println("2 - Sacar");
			System.out.println("3 - Depositar");
			System.out.println("4 - Sair");	
			System.out.println("----------------------------------------");
			
			opcao = sc.nextInt();
			
			switch (opcao) {
			case 1:
				System.out.printf("R$ %.2f%n", saldo);
				break;

			case 2:
				System.out.println("Selecione o valor que deseja sacar: ");
				saque = sc.nextDouble();
				
				if (saque <= 0.0) {
					System.out.println("Valor Invalido");
				} else if (saque > saldo) {
					System.out.println("Saldo insuficiente!");
				}
				else {
					saldo -= saque;
					System.out.println("Saque realizado!");
					System.out.printf("R$ %.2f%n", saldo);
				}
				
				break;

			case 3:
				System.out.println("Selecione o valor que deseja depositar: ");
				
				deposito = sc.nextDouble();
				
				if(deposito <= 0 ) {
					System.out.println("Valor invalido!");
				}
				else {
					saldo += deposito;
					System.out.println("Deposito realizado!");
					System.out.printf("R$ %.2f%n", saldo);
				}
			
				break;

			case 4:
				System.out.println("Encerrando sistema...");
				break;

			default:
				System.out.println("Opção invalida!");
				break;

			}
			
		}

		sc.close();

	}

}
