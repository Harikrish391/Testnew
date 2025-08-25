package crossbrw_testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Cross_Test {
	
	WebDriver driver;
	FirefoxOptions firefox= new FirefoxOptions();
	ChromeOptions chrome= new ChromeOptions();
	EdgeOptions edge= new EdgeOptions();
	@Parameters ("browser")
	
	
	
	@BeforeTest
	public void initialize(String browser) {
		if (browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			System.out.println("firefox launched");
		}
		else if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
			System.out.println("chrome launched");
		}
		
		else if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
			System.out.println("edge launched");
		}	
		else {
			System.out.println("Not launched");
		}
			
		}
	@Test
	public void login() {
		driver.get("https://www.saucedemo.com/");
		
	}
	@AfterTest
	public void exit() {
		driver.close();
	}
	}

