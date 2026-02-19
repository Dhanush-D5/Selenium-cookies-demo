package test;

import java.time.Duration;
import java.util.Date;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CookiesDemoTest {
	
	private WebDriver driver;

	@BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();

       driver.get("https://the-internet.herokuapp.com"); 
    }

    @AfterMethod(alwaysRun = true)
    public void teardown() {
        if (driver != null) driver.quit();
    }

    @Test
    public void create_read_delete_cookie() {
    	
    	 Cookie cookie = new Cookie.Builder("NewCookie", "Dhanush")
    			 .domain("the-internet.herokuapp.com")
    			 .path("/")
    			 .isHttpOnly(false)
    			 .isSecure(true)
    			 .expiresOn(new Date(2026,02,20))
    			 .build();
    	
    	driver.manage().addCookie(cookie);
    	
    	Assert.assertNotNull(driver.manage().getCookieNamed("NewCookie"));
    	Assert.assertEquals(driver.manage().getCookieNamed("NewCookie").getValue(), "Dhanush","Cookie value Mismatch");
    	
    	System.out.println("The cookie fetched is " + driver.manage().getCookieNamed("NewCookie"));
    	Set<Cookie> cookies = driver.manage().getCookies();
    	System.out.println("The total number of cookies retrieved from the domain are : " + cookies.size());
    	
    	
    	 int i= 0 ;
    	for(Cookie c : cookies) {
    		System.out.println("Cookie : " + i++);
    		System.out.print("Name : " + c.getName() + " ");
    		System.out.print("Value : " +c.getValue() + " ");
    		System.out.print("Domain : " +c.getDomain() + " ");
    		System.out.print("Path : " +c.getPath() + " ");
    		System.out.print("Secure : " +c.isSecure() + " ");
    		System.out.println("Expiry : " + c.getExpiry());
    	}
    	
    	driver.manage().deleteCookie(cookie);
    	Assert.assertNull(driver.manage().getCookieNamed("New Cookie"),"Cookie not Deleted");
    
    }
}
