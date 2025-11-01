package finalKeyword;

//the value of the variable, method, class if we give final its constant

class Test {
	final int x = 100;					//final made variable constant, we cannot change the variale
}

public class FinalExample {
	public static void main(String[] args) {
		Test t = new Test();
//		t.x = 200;
		System.out.println(t.x);
	}
}
