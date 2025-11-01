package usingSuper;

public class Student extends Person{
	String name = "Mona";
	void display() {
		System.out.println("Student name: " + name);
		System.out.println("Parent name: " + super.name);
		super.display();
	}
	
	public static void main(String[] args) {
		Student s = new Student();
		s.display();
	}
}
