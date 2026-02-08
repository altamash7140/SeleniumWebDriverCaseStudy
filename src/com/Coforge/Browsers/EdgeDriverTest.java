package com.Coforge.Browsers;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeDriverTest {

	public static void main(String[] args) {
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://opensource-demo.orangehrmlivr.com/");
		driver.manage().window().maximize();
		driver.quit();

	}

}
