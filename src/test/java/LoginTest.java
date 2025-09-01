import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest {
    WebDriver driver;
    LoginPage loginPage;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/");
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void validLoginTest() {
        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        // Verify Dashboard heading appears
        String dashboardText = driver.findElement(By.xpath("//h6[text()='Dashboard']")).getText();
        Assert.assertEquals(dashboardText, "Dashboard", "❌ Login Failed for valid credentials!");
    }
    @Test(priority = 2)
    public void invalidLoginTest() throws InterruptedException {
        driver.get("https://opensource-demo.orangehrmlive.com/");

        loginPage.enterUsername("WrongUser");
        loginPage.enterPassword("WrongPass");
        loginPage.clickLogin();

        Thread.sleep(2000); // wait for error message

        String error = loginPage.getErrorMessage();
        System.out.println("Actual Error: " + error);
        Assert.assertTrue(error.toLowerCase().contains("Invalid credentials"));
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
