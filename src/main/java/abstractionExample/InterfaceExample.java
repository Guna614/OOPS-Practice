package abstractionExample;


interface Shape{
	int len = 10;		//vairables are is static and final
	int width = 10;
	
	void circle();  // all methods are by default abstract methods without implementaion
	
	default void square() {						//default method allowes
		System.out.println("This is square");
	}
	
	static void rectangle() {					//static method allowed
		System.out.println("This is rectangle");
	}
}



public class InterfaceExample implements Shape{//need to implement abstract method else error
	public void circle() {						//need to specify because every method in interface is public 
		System.out.println("This is circle - abstract method");
	}
	
	void triangle() {
		System.out.println("This is triangle");
	}
	
	public static void main(String[] args) {
		
		//Scenerio 1
		
		InterfaceExample ieObj = new InterfaceExample();
		ieObj.circle(); 	//to access default method
		ieObj.square();		//to access abstract method
		
		Shape.rectangle(); 	//to access the static method, we need to use interfaceName.methodName();
		ieObj.triangle();	//to access class methods
		
		System.out.println(Shape.len + Shape.width);	//to access variables
//		System.out.println(ieObj.len + ieObj.width);	//accessable
		
		//Scenerio 2
		Shape sh = new InterfaceExample();
		sh.circle();
		sh.square();
		
		Shape.rectangle(); 		//static method always can be accessed diectly
		
		int len1 = Shape.len;
		System.out.println(len1);
		System.out.println(sh.len + sh.width);
	}
}
