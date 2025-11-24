package com.sheet;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataproviderusingArray {
@Test(dataProvider = "driveTest")
public  void testcase(String val ,String val2 ,int k) {
	System.out.println(val + val2 + k);
}
@DataProvider(name ="driveTest")
public Object[][] getdata() {
	Object [] [] data = { {"today" ,"is" ,1},{"today" ,"is" ,2},{"today" ,"is" ,3}}
			;
	return data;
	
}
}
