package day4testNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTestNG {
	
	   @Test
       public void zepto()
       {
    	   Reporter.log("Hello zepto", true);
       }
	   
	   @Test
	   public void zomato()
	   {
		   Reporter.log("Hello zomato", true);
	   }
	   
	   @Test
	   public void blinkit()
	   {
		   Reporter.log("Hello blinkit", true);
	   }
	   
	   @Test
	   public void jiomart()
	   {
		   Reporter.log("Hello Jiomart", true);
	   }
}
