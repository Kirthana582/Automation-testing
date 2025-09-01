import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DashboardTest {

    WebDriver driver;
    LoginPage loginPage;
    DashboardPage dashboardPage;

    @BeforeClass
    public void setUp() {
        // Launch Chrome
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Navigate to URL
        driver.get("https://opensource-demo.orangehrmlive.com/");

        // Initialize Pages
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
    }

    @Test
    public void verifyDashboardAfterLogin() {
        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        String header = dashboardPage.getHeaderText();
        System.out.println("Actual Header Text: " + header);

        Assert.assertTrue(header.trim().equalsIgnoreCase("Dashboard"), "Login Failed!");
    


        // Example navigation
        dashboardPage.clickPIM();
        dashboardPage.clickAdmin();
}

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
