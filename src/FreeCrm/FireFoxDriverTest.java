package FreeCrm;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FireFoxDriverTest {

	public static void main(String[] args) {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://freecrm.com/");
		driver.manage().window().maximize();
		driver.quit();

	}

}