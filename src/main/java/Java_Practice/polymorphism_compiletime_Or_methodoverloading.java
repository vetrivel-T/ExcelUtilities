package Java_Practice;
	
	class addvalue {	
		
		static int add(int a , int b) {
			return a+b;			
		}			
		double add(double a, double b) {
			return (a+b);
		}
	}
	
	public class polymorphism_compiletime_Or_methodoverloading {		
		public static void main (String[] args) {
				
		addvalue var = new addvalue();
		int name = addvalue.add(55, 55);
		double name1 = var.add(0.0, 0.56);
		
		System.out.println(name);
		System.out.print(name1);
			
		}		
	}
	
	//Having same name in class and method name, only differs in parameters is method over loading or compile time polymorphism.
