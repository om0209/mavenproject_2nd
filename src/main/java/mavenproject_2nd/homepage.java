package mavenproject_2nd;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class homepage {
	@Test
	public void test1() {
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.yessinfotech.com/");
		driver.close();
	}

}
