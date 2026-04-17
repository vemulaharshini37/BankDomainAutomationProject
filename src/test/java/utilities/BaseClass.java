package utilities;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    protected static WebDriver getDriver() {
        return driver.get();
    }

    public static void setDriver(WebDriver webdriver) {
        driver.set(webdriver);
    }

    // Read data from config.properties
    public String readDataFromPropertyFile(String key) {
        Properties prop = new Properties();
        try {
            FileReader fr = new FileReader(System.getProperty("user.dir") + "\\config.properties");
            prop.load(fr);
            return prop.getProperty(key);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }


    // Launch browser
    public void launchBrowser(String browsername) {
        if (browsername == null || browsername.isEmpty()) {
            browsername = readDataFromPropertyFile("browser");
        }

        if (browsername == null || browsername.isEmpty()) {
            throw new RuntimeException("Browser name is null or empty. Check config.properties file.");
        }

        if (browsername.trim().equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            setDriver(new ChromeDriver());
        } else if (browsername.trim().equalsIgnoreCase("edge")) {
            WebDriverManager.edgedriver().setup();
            setDriver(new EdgeDriver());
        } else {
            throw new RuntimeException("Unsupported browser: " + browsername);
        }

        getDriver().manage().window().maximize();
        getDriver().get(readDataFromPropertyFile("url"));
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // Overload for convenience
    public void launchBrowser() {
        launchBrowser(null);
    }

    // Utility methods
    public String getPageTitle() {
        return getDriver().getTitle();
    }

    public void sendKeys(WebElement element, String text) {
        element.sendKeys(text);
    }

    public void clickOnAElement(WebElement element) {
        element.click();
    }

    public String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }

    public void scrollToAnElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].scrollIntoView();", element);
    }

    public void waitUntilElementIsVisible(WebElement element, int time) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(time));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void selectDropdownByIndex(WebElement element, int index) {
        Select dropdown = new Select(element);
        dropdown.selectByIndex(index);
    }

    public static void removeDriver() {
        driver.remove();
    }
}
