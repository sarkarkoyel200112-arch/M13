package day8;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertHello {
	@Test
	public void demo()
	{
		String expectedResult = "Facebook";
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String actualResult = driver.getTitle();
		
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(actualResult, expectedResult);
		System.out.println("step-1");
		System.out.println("step-2");
		soft.assertAll();
	}

}
