package abstraction2;

public class PlayStation extends GameConsole{
	
	void startGame() {
		System.out.println("PlayStation: Game started");
	}
	
	void playingGame() {
		System.out.println("Game in progress");
	}
	
	void stopGame() {
		System.out.println("PlayStation: Game stopped");
	}
	
	public static void main(String[] args) {
		
		GameConsole gc = new PlayStation();
		gc.showBrand();
		gc.startGame();
		gc.playingGame();
		gc.stopGame();
		
		GameConsole gc1 = new Xbox();
		gc1.showBrand();
		gc1.startGame();
		gc1.playingGame();
		gc1.stopGame();
	}
}
