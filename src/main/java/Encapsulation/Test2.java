package Encapsulation;

public class Test2 {
	private String name;
	private int age;
	private String phoneNo;
	
	public Test2() {
	}
	
	public Test2(String name, int age, String phoneNo) {
		this.name = name;
		this.age = age;
		this.phoneNo = phoneNo;
	}
	
	
	public void setAge(int age) {
		if(age >= 18 && age <30 ) {
			this.age = age;
		} else {
			this.age = age;
			System.out.println("not elegible to work: " + age);
		}
	}
	public int getAge() {
		return age;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	
	public void setPhoneNumber(String phoneNo) {
		this.phoneNo = phoneNo;
	}
	public String getPhoneNumber() {
		return phoneNo;
	}
	
	public static void main(String[] args) {
		Test2 student = new Test2("Guna", 21, "8142153557");
		System.out.println("Name: " + student.getName() + ", Age: " +student.getAge() + ", PhoneNumber: " + student.getPhoneNumber());
		
		Test2 student1=new Test2();
		student1.setAge(11);
		student1.setName("Guna");
		student1.setPhoneNumber("9676064451");
		System.out.println("Name: " + student1.getName() + ", Age: " +student1.getAge() + ", PhoneNumber: " + student1.getPhoneNumber());
		
		
	}
}
