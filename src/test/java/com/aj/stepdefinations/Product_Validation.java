package com.aj.stepdefinations;

import com.aj.driverFactory.DriverFactory;
import com.aj.pages.EcomProductPage;
import io.cucumber.java.en.*;
import org.testng.asserts.SoftAssert;

public class Product_Validation {
    EcomProductPage ecomProductPage=new EcomProductPage(DriverFactory.getDriver());
    SoftAssert softAssert=new SoftAssert();
    @When("user click on product menu")
    public void user_click_on_product_menu() {
        ecomProductPage.clickonProductMenu();

    }

    @Then("user naviagte to product page and validate card details")
    public void user_naviagte_to_product_page_and_validate_card_details() {

        ecomProductPage.getTotalProduct();
        ecomProductPage.getLowInStock();


    }
}
