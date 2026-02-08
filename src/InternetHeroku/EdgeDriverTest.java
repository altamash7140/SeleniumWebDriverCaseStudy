package InternetHeroku;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeDriverTest {

	public static void main(String[] args) {
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		driver.quit();

	}

}
