package test;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.HasCapabilities;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.Test;

public class OptionsClassDemo {
	@Test
	public void testOptions() {
		
		EdgeOptions options = new EdgeOptions();
		options.addArguments("--start-maximized");
		options.setAcceptInsecureCerts(true);
		options.setCapability("browserName", "MicrosoftEdge");
		options.setPageLoadStrategy(PageLoadStrategy.EAGER);
		

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("download.default_directory", "C:\\downloads");
		prefs.put("download.prompt_for_download", false);
		options.setExperimentalOption("prefs", prefs);
		
		WebDriver driver = new EdgeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        

       driver.get("https://the-internet.herokuapp.com"); 
       Capabilities caps = ((HasCapabilities)driver).getCapabilities();
       
       System.out.println("Browser : " + caps.getBrowserName());
       System.out.println("Browser Version : " + caps.getBrowserVersion());
       System.out.println("Platform : "+ caps.getPlatformName());
       System.out.println("AcceptInsecureCerts : "+ caps.getCapability("acceptInsecureCerts"));
       System.out.println("PageLoadStrategy : " + caps.getCapability("pageLoadStrategy"));
       driver.quit();
       //System.out.println(null);
	}
}
