package Library;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
		
		public static WebDriver driver;
		
		@BeforeTest(alwaysRun = true)
	    @Parameters("browser")
		public void BrowserSetup(String browser) throws IOException {
			
			switch(browser.toLowerCase()){
				case "chrome":
			
			WebDriverManager.chromedriver().setup();			
			ChromeOptions chromeoptions = new ChromeOptions();			
			chromeoptions.addArguments("disable-infobars", "--disable-notifications", "--disable-extensions",
					"--disable-dev-shm-usage", "--no-sandbox", "--remote-allow-origins=*",
					"--window-size=1920,1080");
			
			driver = new ChromeDriver(chromeoptions);
						
			break;
			
			case "firefox":
				
				WebDriverManager.firefoxdriver().setup();
				FirefoxOptions firefoxoption = new FirefoxOptions();
				firefoxoption.addArguments("disable-infobars", "--disable-notifications", "--disable-extensions",
						"--disable-dev-shm-usage", "--no-sandbox", "--remote-allow-origins=*",
						"--window-size=1920,1080");
				
				driver = new FirefoxDriver(firefoxoption);
				
				break;
							
			case "edge":
				
				WebDriverManager.edgedriver().setup();
				EdgeOptions edgeoption = new EdgeOptions();
				edgeoption.addArguments("disable-infobars", "--disable-notifications", "--disable-extensions",
						"--disable-dev-shm-usage", "--no-sandbox", "--remote-allow-origins=*",
						"--window-size=1920,1080");
				
				driver = new EdgeDriver(edgeoption);
				
				break;
			
			default: 
				throw new IllegalStateException("Unsupported browser: " + browser);
		
		}
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
			driver.get(Utility.read("URL"));
			
			System.out.println("Browser setup successfully");
			
	}
}
