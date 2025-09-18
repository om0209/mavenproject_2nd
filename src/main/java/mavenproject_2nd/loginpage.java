package mavenproject_2nd;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class loginpage {
	@Test
	public void test() {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.yessinfotech.com/");
		driver.close();
	}

}
