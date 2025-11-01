package abstraction;

abstract class Bank {
	
	abstract double getRateOfIntrest();
	
	void displayWelcomeMessage() {
		System.out.println("Welcome to our Banking System");
	}
	
	void showBankType() {
		System.out.println("This is a private bank");
	}
	
}
