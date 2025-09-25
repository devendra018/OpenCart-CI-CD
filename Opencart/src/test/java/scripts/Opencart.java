package scripts;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

public class Opencart {
	
WebDriver driver;
	
	@BeforeClass
	void before() {
//		 ChromeOptions options = new ChromeOptions();
//
//		    // Check if "headless" system property is set to true
//		    String headlessProp = System.getProperty("headless");
//
//		    if (headlessProp != null && headlessProp.equalsIgnoreCase("true")) {
//		        options.addArguments("--headless");
//		        System.out.println("Running in headless mode");
//		    } else {
//		        System.out.println("Running with browser UI");
//		    }

		    driver = new ChromeDriver();
		    driver.get("https://tutorialsninja.com/demo/");
		    driver.manage().window().maximize();
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  }
	
	
	@Test(priority = 1)
	void login() {
		POM p = new POM(driver);
		p.login("viratkohli1800001@gmail.com", "virat");
	}
	
	@Test(priority = 2)
	void search() {
		POM p = new POM(driver);
		p.searchProductAndAddToCart("HP", "2");
	}
	
	@Test(priority = 3)
	void checkout() {
		POM p = new POM(driver);
		p.checkout();
	}
	
	@Test(priority = 4)
	void logout() {
		POM p = new POM(driver);
		p.logout();
	}
	
	@AfterClass
	void after() {
		driver.quit();
	}
}
