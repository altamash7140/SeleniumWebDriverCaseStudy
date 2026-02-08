package HalfEbay;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeDriverTest {

	public static void main(String[] args) {
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://half.ebay.com/");
		driver.manage().window().maximize();
		driver.quit();

	}

}
