package abstraction;

//Main class
public class AbstractionExample {
 public static void main(String[] args) {
     WashingMachine wm = new LGWashingMachine();
     wm.start();
     wm.stop();
 }
}

//Abstract class
abstract class WashingMachine {
 // Abstract method (no body)
 abstract void start();

 // Concrete method
 void stop() {
     System.out.println("Washing machine stopped.");
 }
}

//Subclass that implements the abstract method
class LGWashingMachine extends WashingMachine {
 void start() {
     System.out.println("LG Washing machine started. Washing clothes...");
 }
}

