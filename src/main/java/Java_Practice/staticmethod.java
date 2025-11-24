package Java_Practice;
class name{
	int mark = 0;
	static String student = "Pradhish";
}
public class staticmethod {
	public static void main(String[] args) {
		name markvalue = new name();
		int value = markvalue.mark = 67;		
		name.student = "pradhish";		
		name.student = "Pradheesh Kumar";		
		System.out.println(value);
		System.out.print(name.student);
		

	}

}

//For static method are variable we can directly call with the class name.
//For non static methods or variable we have to initiate object and then need call the variables.