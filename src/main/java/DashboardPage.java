

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DashboardPage {
    WebDriver driver;

    // Locators
    By dashboardHeader = By.xpath("//h6[contains(text(),'Dashboard')]");
    By pimMenu = By.xpath("//span[text()='PIM']");
    By adminMenu = By.xpath("//span[text()='Admin']");

    // Constructor
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public String getHeaderText() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader));
        return header.getText();
    }

    public void clickPIM() {
        driver.findElement(pimMenu).click();
    }

    public void clickAdmin() {
        driver.findElement(adminMenu).click();
    }
}
