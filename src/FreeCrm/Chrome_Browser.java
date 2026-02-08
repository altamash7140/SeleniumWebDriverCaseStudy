package FreeCrm;

import org.openqa.selenium.chrome.ChromeDriver;

public class Chrome_Browser {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://freecrm.com/");		
		driver.manage().window().maximize();
		

	}

}