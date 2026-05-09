package day8;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	public void demo()
	{
		String expectedResult = "Facebook";
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String actualResult = driver.getTitle();
		
		Assert.assertEquals(expectedResult, actualResult);
		System.out.println("step-1");
		System.out.println("step-2");
	}

}
