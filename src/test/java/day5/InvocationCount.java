package day5;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class InvocationCount {
      @Test(invocationCount = 4, threadPoolSize = 2)
      public void sample()
      {
    	  WebDriver driver = new ChromeDriver();
    	  driver.manage().window().maximize();
    	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    	  driver.get("https://demowebshop.tricentis.com/");
    	  
    	  driver.findElement(By.id("small-searchterms")).sendKeys("sunglasses");
    	  driver.findElement(By.xpath("//input[@value='Search']")).click();
      }
}
