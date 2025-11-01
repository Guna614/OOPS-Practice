package Encapsulation;

public class Test {
	private double balance;
	
	public Test(double currentBalance) {
		balance = currentBalance;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void deposit(double amount) {
		balance += amount;
	}
	
	public void withDrawl(double amount) {
		balance -= amount;
	}
	
	public static void main(String[] args) {
		Test atm = new Test(7500.0);
		System.out.println("For the first Deposit: " + atm.getBalance());
		atm.deposit(7500.0);
		System.out.println("For the second Deposit: " + atm.getBalance());
		
		atm.withDrawl(5000);
		System.out.println("First WithDrawl: " + atm.getBalance());
		
		atm.withDrawl(10000);
		System.out.println("Total amount withdrawl: " + (int)atm.getBalance());

	}
}
