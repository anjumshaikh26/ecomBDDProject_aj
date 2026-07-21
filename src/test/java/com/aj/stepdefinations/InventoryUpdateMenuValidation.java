package com.aj.stepdefinations;

import com.aj.Utils.Utility;
import com.aj.driverFactory.DriverFactory;
import com.aj.pages.EcomDashboardPage;
import com.aj.pages.EcomInventoryUpdatePage;
import io.cucumber.java.en.*;

public class InventoryUpdateMenuValidation {
    EcomInventoryUpdatePage ecomInventoryUpdatePage=new EcomInventoryUpdatePage(DriverFactory.getDriver());
   EcomDashboardPage ecomDashboardPage=new EcomDashboardPage(DriverFactory.getDriver());
    @When("user click on inventory update menu")
    public void user_click_on_inventory_update_menu() throws InterruptedException {

        ecomInventoryUpdatePage.clickOnInventoryUpdateLink();
        Thread.sleep(2000);
        ecomDashboardPage.handlePopUp();

        Utility.zoomOut(DriverFactory.getDriver());

    }

    @Then("user validate the inventory update table details")
    public void user_validate_the_inventory_update_table_details() throws InterruptedException {

        ecomInventoryUpdatePage.getInventoryUpdateTableHeader();
        //Thread.sleep(3000);
        ecomInventoryUpdatePage.getInventoryTableData();
    }
}
