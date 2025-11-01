package inheritance;

class Animals {
	void eat() {
		System.out.println("Animal is eating...");
	}
}
class Cat1 extends Animals{
	void meow() {
		System.out.println("Cat is meowing...");
	}
}

class Dog1 extends Animals {
	void bark() {
		System.out.println("Dog is barking...");
	}
}

class Main {
	public static void main(String[] args) {
		Dog1 d = new Dog1();
		d.bark();
		d.eat();
		
		Cat1 c = new Cat1();
		c.eat();
		c.meow();
	}
}