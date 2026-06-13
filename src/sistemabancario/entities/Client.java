package sistemabancario.entities;

public class Client {
	
	private double balance;
	private String name;

	
	public Client(double balance, String name) {
		this.balance = balance;
		this.name = name;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void withdrawal(double value) {
		balance -= value;
	}
	
	public void bankDeposit(double value) {
		balance += value;
	}
	
	public String toString() {
		return String.format("%n Name: ") 
				+name
				+" | balance: "
				+String.format("R$ %.2f%n", balance);
	}
	
	
}
