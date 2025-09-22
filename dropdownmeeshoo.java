package SeleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dropdownmeeshoo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://www.meesho.com/women-ethnic-wear/clp/1hjl");
		Thread.sleep(3000);
		WebElement we = driver.findElement(By.className("Selectstyled"));
		we.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		we.sendKeys(Keys.ARROW_DOWN);
	}
	}


