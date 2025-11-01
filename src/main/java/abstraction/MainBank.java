package abstraction;

import java.util.Scanner;

public class MainBank {  
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("============== Welcome to bank info system: ===========");
		System.out.println("Choose you bank by number: ");
		System.out.println("1. HDFC Bank");
		System.out.println("2. SBI Bank");
		System.out.println("3. SC Bank");
		System.out.println("4. ICICI Bank");
		System.out.print("Choose your bank: ");
		
		int choice = sc.nextInt();
		
		Bank bank = null;
		switch(choice) {
			case 1: bank = new HDFCBank();
			break;
			case 2: bank = new SBIBank();
			break;
			case 3: bank = new SCBank();
			break;
			case 4: bank = new ICICIBank();
			break;
			default:
				System.out.println("Invalid choice!");
				System.exit(0);
		}
		
		
		bank.displayWelcomeMessage();
		bank.showBankType();
		System.out.println("Rate of Intrest: " + bank.getRateOfIntrest() + "%");
		sc.close();
	}
}
