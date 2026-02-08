package TestingBlog;

import org.openqa.selenium.edge.EdgeDriver;

public class EdgeDriverTest {

	public static void main(String[] args) {
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://only-testing-blog.blogspot.com/2014/05/form.html");
		driver.manage().window().maximize();
		driver.quit();

	}

}
