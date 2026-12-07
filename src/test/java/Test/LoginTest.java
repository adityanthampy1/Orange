package Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Login.LoginPage;

public class LoginTest {

    WebDriver driver;
    String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    String username = "Admin";
    String password = "admin123";

    @Test
    public void verifyLogin() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
        LoginPage login = new LoginPage(driver);
        login.enteruser(username);
        login.enterpass(password);
        login.clickLogin();

        Assert.assertTrue(login.DashboardDispayed(),"Login Failed!");
        System.out.println("Login Successful!");
        driver.quit();
    }
}

