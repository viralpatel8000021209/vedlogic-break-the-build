package AutomationTest.vedlogic.pages;

import AutomationTest.vedlogic.config.ConfigReader;
import AutomationTest.vedlogic.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private final WebDriver driver;
    private final WaitUtils waitUtils;

    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver, ConfigReader.getInt("explicitWait"));
    }

    public void open() {
        driver.get(ConfigReader.get("baseUrl"));
    }

    public void enterUsername(String username) {
        WebElement element = driver.findElement(usernameInput);
        waitUtils.waitForVisibility(element);
        element.clear();
        element.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement element = driver.findElement(passwordInput);
        element.clear();
        element.sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public void loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    private final By errorMessage =
            By.cssSelector("[data-test='error']");

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }
}
