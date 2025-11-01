package abstraction2;

public class Xbox extends GameConsole{
	void startGame() {
		System.out.println("Xbox: Game started");
	}
		
	void playingGame() {
		System.out.println("Xbox: Game in progress");
	}
		
	void stopGame() {
		System.out.println("Xbox: Game stopped");
	}
	
	void getControllerType() {
		System.out.println("Xbox Elite Controller");
	}

}
