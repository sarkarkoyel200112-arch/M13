package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NinjaCRMTestCase4 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("http://49.249.28.218:8098/");
		
		Thread.sleep(1000);
		
		driver.findElement(By.id("username")).sendKeys("hellobeauty");
		driver.findElement(By.id("inputPassword")).sendKeys("beauty@99");
		
		driver.findElement(By.xpath("//button[text()='Sign In']")).click();

	}

}
