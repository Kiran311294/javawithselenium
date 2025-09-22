package SeleniumProject;

import org.openqa.selenium.chrome.ChromeDriver;

public class lounchbroser {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 ChromeDriver driver=new ChromeDriver();
		 Thread.sleep(3000);
		 driver.get("https://git-scm.com/downloads/win");
	}

}
