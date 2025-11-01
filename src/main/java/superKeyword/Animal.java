package superKeyword;

public class Animal {
	String color = "Black";
	
	void eat() {
		System.out.println("Eating...");
	}
	
	Animal(){
		System.out.println("This is Animal class constructor");
	}
	
	Animal(String name){
		System.out.println(name);
	}
	
}

class Dog extends Animal{
	String color = "Lavender";
	
	void diaplayColor() {
		System.out.println(super.color);	//call immidate parent class variable
	}
	
	void eat() {
//		System.out.println("Eating bread");
		super.eat();    	 				//invoke immediate parent class method called
	}
	
	Dog(){
		
		//super is optional, with out super also we get the parent class constructor but default
		super();							//invoke immediate parent class constructor
//		System.out.println("This is Dog class constructor");
	}
	
	
	Dog(String name){
		super(name);
	}
}
