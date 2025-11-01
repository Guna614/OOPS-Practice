//multilevel inheritence
package inheritance;

public class Puppy extends Dog{
	void weep() {
		System.out.println("Weeping...");
	}
	
	public static void main(String[] args) {
		Puppy p = new Puppy();
		p.bark();
		p.eat();
		p.weep();
	}

}
