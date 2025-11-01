package finalKeyword;

class Test1{
	final void m1() {								//method is constant cannot be changed
		System.out.println("this is m1 method");
	}
}

class Test2 extends Test1{
//	void m1() {
//		System.out.println("this is m1 from Test1");
//	}

}


public class FinalMethod {
	public static void main(String[] args) {
		Test2 t2 = new Test2();
		t2.m1();
	}
}
