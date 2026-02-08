package com.Coforge.Browsers;

import org.openqa.selenium.firefox.FirefoxDriver;

public class FireFoxDriverTest {

	public static void main(String[] args) {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://support.saucelabs.com/s/login/?language=en_US");
		driver.manage().window().maximize();
		driver.quit();

	}

}
