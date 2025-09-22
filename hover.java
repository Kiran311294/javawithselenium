package SeleniumProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class hover {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver cd =new ChromeDriver();
		cd.get("https://www.flipkart.com/");
		cd.manage().window().maximize();
		WebElement wb= cd.findElement(By.xpath("//span[.='Electronics']"));
		Actions a= new Actions(cd);
		a.moveToElement(wb).perform();
		

	}

}
