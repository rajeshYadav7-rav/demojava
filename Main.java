package Workshop6;

public class Main {
	public static void main(String [] args) {
		Main m = new Main();
		m.studentInfo();
	}
	public void studentInfo() {
		Student s = new Student();
		
		System.out.println("Rhe name is:" +s.name);
		System.out.println("Rhe name is "+s.age);
		System.out.println("Rhe name is "+s.module);
		
	}
	public int getage() {
		Student s=new Student();
		return s.age;
	}

}
