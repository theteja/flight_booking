package pages;

import org.openqa.selenium.*;

public class ConfirmationPage {

    WebDriver driver;

    public ConfirmationPage(WebDriver driver) {
        this.driver = driver;
    }

    By confirmationMsg =
            By.tagName("h1");

    public String getConfirmationMessage() {

        return driver.findElement(confirmationMsg).getText();
    }
}