package HalfEbay;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FireFoxDriverTest {

	public static void main(String[] args) {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://half.ebay.com/");
		driver.manage().window().maximize();
		driver.quit();

	}

}