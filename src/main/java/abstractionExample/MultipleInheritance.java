package abstractionExample;

public class MultipleInheritance implements I1, I2{
	
	public void m1() {
		System.out.println("This is m1");
	}
	
	public void m2() {
		System.out.println("This is m2");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//multiple inheritancle and can be 1 class can be extended
		//Example: MultipleInheritance extends c1 implements I1, I2
		MultipleInheritance mi = new MultipleInheritance();
		mi.m1();
		mi.m2();
		System.out.println(mi.x);
		System.out.println(mi.y);
		System.out.println(mi.x + mi.y);
	}

}
