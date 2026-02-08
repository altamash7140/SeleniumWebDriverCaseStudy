package InternetHeroku;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FireFoxDriverTest {

	public static void main(String[] args) {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		driver.quit();

	}

}