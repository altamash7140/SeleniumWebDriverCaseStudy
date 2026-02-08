package FreeCrm;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeDriverTest {

	public static void main(String[] args) {
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://freecrm.com/");
		driver.manage().window().maximize();
		driver.quit();

	}

}
