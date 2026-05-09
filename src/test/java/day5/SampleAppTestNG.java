package day5;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SampleAppTestNG {
        @Test
        public void ninzaCRM()
        {
        	WebDriver driver = new ChromeDriver();
        	driver.manage().window().maximize();
        	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        	driver.get("http://49.249.28.218:8098/");
        	driver.findElement(By.id("username")).sendKeys("rmgyantra");
        	driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
        	driver.findElement(By.xpath("//button[text()='Sign In']")).click();
        }
        
        @Test
        public void instagramLogin()
        {
        	WebDriver driver = new ChromeDriver();
        	driver.manage().window().maximize();
        	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        	driver.get("https://www.instagram.com/");
        	driver.findElement(By.name("email")).sendKeys("rmgyantra");
        	driver.findElement(By.name("pass")).sendKeys("rmgy@9999");
        	driver.findElement(By.xpath("//span[text()='Log in']")).click();
        }
}
