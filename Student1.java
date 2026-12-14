package Com.Oops;

public class Student1 {
	int id;
	String name;
	Student1(){
		id=101;
		name="Hemanth";
		
	}
void display() {
	System.out.println(id);
	System.out.println(name);
	
	
}
	public static void main(String[] args) {
		Student1 s1 =new Student1();
		s1.display();

	}

}
