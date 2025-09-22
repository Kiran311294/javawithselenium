package SeleniumProject;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class formautomation {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver cd=new ChromeDriver();
		cd.get("https://grotechminds.com/registration");
		cd.manage().window().maximize();
		WebElement firstname=cd.findElement(By.id("fname"));
		firstname.sendKeys("Kiran");
		Thread.sleep(3000);
		Actions a=new Actions(cd);
		a.doubleClick(firstname).perform();
		WebElement lastname=cd.findElement(By.id("lname"));
		lastname.sendKeys("Auti");
		WebElement email=cd.findElement(By.id("email"));
		email.sendKeys("autikiran20@gmail.com");
		WebElement pass=cd.findElement(By.id("password"));
		pass.sendKeys("kiran@123");
		WebElement radio=cd.findElement(By.id("Female"));
		a.click(radio).perform();
		WebElement padd=cd.findElement(By.id("Present-Address"));
		padd.sendKeys("fhgjhghjfsgchksgfhkfkjv");
		a.doubleClick(padd).perform();
		padd.sendKeys(Keys.CONTROL+"c");
		WebElement ppadd=cd.findElement(By.id("Permanent-Address"));
		ppadd.sendKeys(Keys.CONTROL+"v");
		WebElement pincode=cd.findElement(By.id("Pincode"));
		pincode.sendKeys("300030");
		WebElement file=cd.findElement(By.id("file"));
		file.sendKeys("C:\\Users\\autik\\Documents\\temp\\OneDC_Updater");
		WebElement button=cd.findElement(By.name("Submit"));
		button.click();
		
	}

}
