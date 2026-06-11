package pages;

import org.openqa.selenium.*;
import java.util.List;

public class FlightsPage {

    WebDriver driver;

    public FlightsPage(WebDriver driver) {
        this.driver = driver;
    }

    By flightRows =By.xpath("//table/tbody/tr");

    By chooseFlightBtn =By.xpath("(//input[@value='Choose This Flight'])[1]");

    public boolean verifyFlightsDisplayed() {

        List<WebElement> flights = driver.findElements(By.cssSelector("table.table tbody tr"));
        System.out.println("Total Flights Found : " + flights.size());
        return flights.size() > 0;
    }

    public void chooseFlight() {

        driver.findElement(chooseFlightBtn).click();
    }
}