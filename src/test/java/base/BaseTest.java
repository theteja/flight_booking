package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

    public static WebDriver driver;

    @BeforeMethod
    public void setup() {

    	ChromeOptions options = new ChromeOptions();

    	options.addArguments("--headless=new");
    	options.addArguments("--disable-dev-shm-usage");
    	options.addArguments("--no-sandbox");

    	driver = new ChromeDriver(options);

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://blazedemo.com/");
    }

    @AfterMethod
    public void tearDown() {

        if(driver!=null) {
            driver.quit();
        }
    }
}
