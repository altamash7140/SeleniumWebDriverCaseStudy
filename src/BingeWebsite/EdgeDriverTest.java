package BingeWebsite;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeDriverTest {

	public static void main(String[] args) {
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://binge.com/");
		driver.manage().window().maximize();
		driver.quit();

	}

}
