package Java_Practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class array {
	public static void main(String[] args) {
//array
	String  cars [] = { "suzuki","honda","hyundai"};
	for(int i =0;i<cars.length;i++) {
		System.out.println(cars[i]);
	}
	
	
	//string
	
	String originalStr = "Velan";
	
	/*
	 * for (int i = 0; i < originalStr.length()-1; i) {
	 * System.out.println(originalStr.charAt(i)); // reversedStr =
	 * originalStr.charAt(i) + reversedStr; }
	 */
	StringBuffer reversestring =  new StringBuffer(originalStr);
	String value =reversestring.reverse().toString();
	for (int i = 0; i<value.length();i++) {
		System.out.println(value.charAt(i));
	}
	System.out.println(reversestring.reverse().toString());
	
	
	List<String> Names = new ArrayList<String> ();
	
	Names.add("Vetri");
	Names.add("vijay");
	Names.add("Amaresh");
	Names.add("Manoj");
	Names.add("DhivaKAR");
	
	for(String i: Names)
	{
		System.out.println(i);
	}
	Iterator <String> rooms = Names.iterator();
	while(rooms.hasNext()) {
		String boys = rooms.next();
		System.out.print(  " " + boys +" " );
		
		
		//Hashmap
		
		HashMap<Integer,String> Map =  new HashMap<Integer,String> ();
		
		
		Map.put(1, "siva");
		Map.put(2, "sathya");
		Map.put(3, "Subah");
		Map.put(4, "Goku");
		Map.put(5, "Murga");
		
		
		//Entryset it will store both key & value in a set 
		Set data =Map.entrySet();
		
		//loop the hashmap by using iterator
		Iterator loop = data.iterator();
		
		//by using map.entry seperate the key & value and then we can retrive it 
		while(loop.hasNext()) {
			//
		Map.Entry  mp =( Map.Entry)loop.next();
	System.out.println("Key : " +	mp.getKey() +"," +"Value :"+ mp.getValue());
		}
		
		
		
		
		
		
	}
	}
			
	}

