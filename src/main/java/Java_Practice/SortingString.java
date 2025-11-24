package Java_Practice;

public class SortingString {

	public static void main(String[] args) {
		String Name = "pradheeshkumar";
		
		char[] ch = Name.toCharArray();
		
		for(int i = 0 ; i<ch.length;i++) {
			for(int j = i+1 ; j<ch.length;j++) {
				if(ch[j]<ch[i]) {
					char temp = ch[j];
					ch[j] = ch[i];
					ch[i] = temp;
					
					
				}
			}
		}
		
		System.out.print(ch);
	}

}
