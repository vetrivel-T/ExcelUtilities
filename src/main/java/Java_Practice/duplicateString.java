package Java_Practice;

public class duplicateString {

	public static void main(String[] args) {
		String Name = "Pradheesh Kumar";
		String Namenew = Name.toLowerCase();
		
		char[] ch = Namenew.toCharArray();
		int count = 0;
		
		for(int i =0;i<ch.length;i++) {
			for (int j = i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					System.out.println(ch[j]);
					count++;
				}
			}
		}
		System.out.println(count);

	}

}
