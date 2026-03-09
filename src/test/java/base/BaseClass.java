package base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class BaseClass {
	
	public static Properties config = new Properties();
	public static WebDriver driver = null;
	public static Logger logs= LogManager.getLogger(BaseClass.class);
	
	
	@BeforeMethod()
	public static void init() throws IOException {
		
		if(driver==null) {
			
			FileInputStream fis = new FileInputStream(
			System.getProperty("user.dir") + "/src/test/resources/properties/config.properties");
			config.load(fis);
			logs.debug("Loading the config property file");
			
			if (config.getProperty("browser").equals("chrome")) {

				ChromeOptions options = new ChromeOptions();
				options.addArguments("--Automation");
				options.addArguments("--incognito");
			    options.addArguments("--disable-notifications");
			    options.addArguments("--disable-save-password-bubble");
			    options.addArguments("--disable-features=PasswordLeakDetection");
 
			    Map<String, Object> prefs = new HashMap<>();
			    prefs.put("credentials_enable_service", false);
			    prefs.put("profile.password_manager_enabled", false);
			    prefs.put("profile.password_manager_leak_detection", false);

			    options.setExperimentalOption("prefs", prefs);
			    
				driver= new ChromeDriver(options);
				logs.debug("Chrome browser launched");
			}
	
			else if(config.getProperty("browser").equals("firefox")) {
				driver= new FirefoxDriver();
				logs.debug("Firefox browser launched");
			}
	
			else if(config.getProperty("browser").equals("edge")) {
				driver= new EdgeDriver();
				logs.debug("Edge browser launched");
			}

		driver.get(config.getProperty("testsiteURL"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
	}

	@AfterMethod()
	public static void closeBrowser() {
		
		if(driver!=null) {
			driver.quit();
			logs.debug("Browser closed");
			driver= null;
		}
	}
}
