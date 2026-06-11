package pages;

import org.openqa.selenium.*;

public class PurchasePage {

    WebDriver driver;

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
    }

    By totalCost = By.xpath("//p[contains(text(),'Price')]");

    By name = By.id("inputName");

    By address = By.id("address");

    By city = By.id("city");

    By state = By.id("state");

    By zipCode = By.id("zipCode");

    By cardType = By.id("cardType");

    By creditCardNumber = By.id("creditCardNumber");

    By creditMonth = By.id("creditCardMonth");

    By creditYear = By.id("creditCardYear");

    By nameOnCard = By.id("nameOnCard");

    By purchaseBtn = By.cssSelector("input[type='submit']");
    public boolean verifyPurchasePage() {

        return driver.findElement(totalCost).isDisplayed();
    }

    public void enterBookingDetails() throws InterruptedException {

        driver.findElement(name)
                .sendKeys("Sai Teja");
        Thread.sleep(1000);
        driver.findElement(address).sendKeys("Main Street");
        Thread.sleep(1000);
        driver.findElement(city).sendKeys("Hyderabad");
        Thread.sleep(1000);
        driver.findElement(state).sendKeys("Telangana");
        Thread.sleep(1000);
        driver.findElement(zipCode).sendKeys("500001");
        Thread.sleep(1000);
        driver.findElement(creditCardNumber).clear();

        driver.findElement(creditCardNumber).sendKeys("4111111111111111");
        Thread.sleep(1000);
        driver.findElement(creditMonth).clear();

        driver.findElement(creditMonth).sendKeys("12");

        driver.findElement(creditYear).clear();

        driver.findElement(creditYear) .sendKeys("2028");

        driver.findElement(nameOnCard) .sendKeys("Sai Teja");
        Thread.sleep(2000);
    }

    public void clickPurchaseFlight() {

        driver.findElement(purchaseBtn).click();
    }
}
    
    
    