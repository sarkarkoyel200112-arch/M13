package day6;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderInTwoDimensions {
    @Test(dataProvider="login")
	public void login(String username, String password) {
		System.out.println(username+"=="+password);
	}
    
    @DataProvider
    public Object[][] login(){
    	Object[][] obj = new Object[3][2];
    	obj[0][0]="Virat";
    	obj[0][1]="Virat18";
    	obj[1][0]="Dhoni";
    	obj[1][1]="Dhoni12";
    	obj[2][0]="Kohli";
    	obj[2][1]="Kohli23";
    	return obj;
    }

}
