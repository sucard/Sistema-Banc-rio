package sistemabancario;
import java.util.Scanner;
import java.util.Locale;
import sistemabancario.entities.Client;

public class Program {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		
		Scanner sc = new Scanner(System.in);

		int option = 0;
		double value; 
			
		System.out.println("Please insert your name: ");
		String name = sc.nextLine();
		
		Client client = new Client(0.00, name);
	
		System.out.println("Welcome " + name);

		while (option != 4) {

			System.out.println("----------------------------------------");
			System.out.println("Please, select the option you'd like to work on: ");
			System.out.println("----------------------------------------");
			System.out.println("1 - Bank balance");
			System.out.println("2 - Withdrawal");
			System.out.println("3 - Deposit");
			System.out.println("4 - Exit");	
			System.out.println("----------------------------------------");
			
			option = sc.nextInt();
			
			switch (option) {
			case 1:
				System.out.println(client);
				break;

			case 2:
				System.out.println("Insert the amount you'd like to Withdraw: ");
				value = sc.nextDouble();
				
				if (value <= 0.0) {
					System.out.println("Invalid value");
				} else if (value > client.getBalance()) {
					System.out.println("Insufficient balance");
				}
				else {
					client.withdrawal(value);
					System.out.println("Withdrawal successful!");
					System.out.println(client);
				}
				
				break;

			case 3:
				System.out.println("Insert the amount you'd like to deposit: ");
				
				value = sc.nextDouble();
				
				if(value <= 0 ) {
					System.out.println("Invalid value");
				}
				else {
					client.bankDeposit(value);
					System.out.println("Deposit successful!");
					System.out.println(client);
				}
			
				break;

			case 4:
				System.out.println("Shutting down the system...");
				break;

			default:
				System.out.println("Invalid option!");
				break;

			}
			
		}

		sc.close();

	}

}
