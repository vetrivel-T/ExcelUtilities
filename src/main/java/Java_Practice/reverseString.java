package Java_Practice;

public class reverseString {

	public static void main(String[] args) {
		
		String Name = "Pradhish";
		String tostore = "";
		
		char ch;
		
		for(int i =0;i<Name.length();i++) {
			ch = Name.charAt(i);
			tostore = ch+tostore;	
		}
		System.out.println(tostore);
		
	}

}
