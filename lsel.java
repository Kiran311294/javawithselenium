package SeleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class lsel {

	public static void main(String[] args) throws InterruptedException
	
	{
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		driver.manage().window().minimize();
		driver.manage().window().maximize();
		WebElement we= driver.findElement(By.id("email"));
		we.sendKeys("autikiran@gmail.com");
		WebElement we1= driver.findElement(By.id("pass"));
		we1.sendKeys("letmetest@123");
		WebElement we2= driver.findElement(By.xpath("//button"));
		we2.click();
	}
}
