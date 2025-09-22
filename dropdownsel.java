package SeleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdownsel {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.amazon.com/");
		Thread.sleep(3000);
		//driver.manage().window().minimize();
		driver.manage().window().maximize();
		WebElement e1= driver.findElement(By.xpath("//button"));
		e1.click();
		WebElement e2= driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
		Select s1=new Select(e2);
		s1.deselectByVisibleText("baby");
		

	}

}
