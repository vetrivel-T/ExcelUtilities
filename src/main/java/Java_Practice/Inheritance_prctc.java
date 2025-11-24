package Java_Practice;

 class Inheritance {
	
		String NameoftheAward = "Star of the Month";
	}
	
	class employeename extends Inheritance{
		String Nameoftheemployee = "Pradheesh Kumar";
	
	
	}
	
	
	public class Inheritance_prctc{
	public static void main(String[] args) {
		
		employeename award = new employeename();
		
		String printaward = award.NameoftheAward;
		
		System.out.print(printaward);
		
	}

	}


