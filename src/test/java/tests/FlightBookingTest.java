package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.*;

@Listeners(listeners.TestListener.class)

public class FlightBookingTest extends BaseTest {

    @Test
    public void bookFlightTest() throws InterruptedException {

        HomePage home = new HomePage(driver);

        home.selectDeparture("Boston");
        home.selectDestination("London");
        Thread.sleep(2000);
        home.clickFindFlights();
        System.out.println("Selected Departure and Destination Successfully");

        FlightsPage flights = new FlightsPage(driver);
        Assert.assertTrue(flights.verifyFlightsDisplayed());
        flights.chooseFlight();
        Thread.sleep(2000);
        System.out.println("Flight choosen Successfully");
        
        
        PurchasePage purchase = new PurchasePage(driver);
        Assert.assertTrue(purchase.verifyPurchasePage());
        purchase.enterBookingDetails();
        Thread.sleep(2000);
        purchase.clickPurchaseFlight();
        System.out.println("Purchased Successfully");

        ConfirmationPage confirm = new ConfirmationPage(driver);
        Assert.assertTrue(confirm.getConfirmationMessage().contains("Thank you for your purchase today!"));
        Thread.sleep(2000);
        System.out.println("Flight Booking Completed Successfully");
    }
}