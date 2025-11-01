package abstraction2;

abstract class GameConsole {
	abstract void startGame();
	abstract void playingGame();
	abstract void stopGame();
	
	void showBrand() {
		System.out.println("Welcome to you Gaming Console! ");
	}
	
	void getControllerType() {
		System.out.println("DuelSence Wireless Controller");
	}
	
	void connectToInternet() {
		
	}
}
