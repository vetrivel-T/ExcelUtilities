package Java_Practice;
class teacher{
	void name() {
	System.out.println("Name of the Teacher");
	}
}
class student1 extends teacher{
	void name() {
		System.out.print("teacher calling student 1");
	}
}
class student2 extends teacher{
	void name() {
		System.out.print("teacher calling student 2");
	}
}
public class Runtime_polymorphism_Methoroverrirding {	
	public static void main (String[] args) {		
		teacher calling = new student1();
		teacher calling1 = new student2();			
		calling.name();
		calling1.name();	
		
	}
}

//when parent class variable refers to child class is called run time polymorphism. we can achieve this using extends keyword to child class.