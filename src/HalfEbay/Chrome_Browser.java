package HalfEbay;

import org.openqa.selenium.chrome.ChromeDriver;

public class Chrome_Browser {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://half.ebay.com/");		
		driver.manage().window().maximize();
		
	}

}