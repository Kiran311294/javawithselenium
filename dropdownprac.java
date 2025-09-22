package SeleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dropdownprac {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver cd =new ChromeDriver();
		cd.get("https://semantic-ui.com/modules/dropdown.html");
		cd.manage().window().maximize();
		WebElement wb= cd.findElement(By.className("ui"));
		wb.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(2000);
		
		

	}

}
