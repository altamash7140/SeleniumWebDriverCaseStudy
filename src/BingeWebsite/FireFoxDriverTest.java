package BingeWebsite;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FireFoxDriverTest {

	public static void main(String[] args) {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://binge.com/");
		driver.manage().window().maximize();
		driver.quit();

	}

}