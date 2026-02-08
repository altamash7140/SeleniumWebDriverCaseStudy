package TestingBlog;

import org.openqa.selenium.chrome.ChromeDriver;

public class Chrome_Browser {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://only-testing-blog.blogspot.com/2014/05/form.html");		
		driver.manage().window().maximize();
		
	}

}