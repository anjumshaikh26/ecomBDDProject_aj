package com.aj.stepdefinations;

import com.aj.Utils.Utility;
import com.aj.driverFactory.DriverFactory;
import com.aj.pages.EcomDashboardPage;
import com.aj.pages.EcomOrderPage;
import io.cucumber.java.en.*;

public class OrderMenuValidation {
    EcomDashboardPage ecomDashboardPage=new EcomDashboardPage(DriverFactory.getDriver());
    EcomOrderPage ecomOrderPage=new EcomOrderPage(DriverFactory.getDriver());
    @When("user click on order menu")
    public void user_click_on_order_menu() throws InterruptedException {
        ecomOrderPage.clickOnOrderMenu();
        Utility.zoomOut(DriverFactory.getDriver());
        Thread.sleep(2000);
        ecomDashboardPage.handlePopUp();


    }

    @Then("user validate the total order count")
    public void user_validate_the_total_order_count() throws InterruptedException {
        ecomOrderPage.getAdminPageTitle();
        Thread.sleep(2000);
    }
}
