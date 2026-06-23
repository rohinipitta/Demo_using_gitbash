package wipro_2026.maven_demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickDemo {

	public static void main(String[] args) {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 driver.get("https://semoqa.com/buttons");
		 WebElement button=driver.findElement(By.id("doubleClickBtn"));
		 Actions act=new Actions(driver);
		 act.doubleClick(button).perform();
		 System.out.println("Double click performed succesfully");
		 driver.quit();
		 

	}

}
