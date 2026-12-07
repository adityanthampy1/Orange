package Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
			
		WebDriver driver;
		
		By username = By.xpath("//input[@placeholder='Username']"); 
		By password = By.xpath("//input[@placeholder='Password']"); 
		By loginButton=By.xpath("//button[@type='submit']");
		By dashboard = By.xpath("//h6[text()='Dashboard']");
		
		public void enteruser(String u){
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.findElement(username).sendKeys(u);
		}
		public void enterpass(String p) {
			driver.findElement(password).sendKeys(p);
			
		}
		public void clickLogin() {
	        driver.findElement(loginButton).click();
		}
		public boolean DashboardDispayed() {
		    return driver.findElement(dashboard).isDisplayed();
		}
		public LoginPage(WebDriver driver) {
		    this.driver = driver;
		}
		
	}


