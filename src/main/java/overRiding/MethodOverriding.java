package overRiding;

class XYZ{
	void m1(int a) {
		System.out.println(a);
	}
	
	void m2(int b) {
		System.out.println(b);
	}
}

class ABC extends XYZ{
	void m1(int a) { 					//Overriding
		System.out.println(a * a);
	}
	
	void m2(int b) {					//Overriding
		System.out.println(b * b);
	}
	
	void m2(int b, int a) {				//overLoading
		System.out.println(a + b);
	}
	
	void m2(double a, double b) {		//overLoading
		System.out.println(b + b);
	}
}


public class MethodOverriding {
	public static void main(String[] args) {
		ABC abcObj = new ABC();
		abcObj.m1(10);
		abcObj.m2(20);
		abcObj.m2(5, 5);
		abcObj.m2(5.0, 5.0);
	}
}
