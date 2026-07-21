package com.aj.stepdefinations;

import com.aj.driverFactory.DriverFactory;
import com.aj.pages.EcomDashboardPage;
import com.aj.pages.EcomLoginPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.asserts.SoftAssert;

public class DashboardValidation {
    EcomLoginPage ecomLoginPage=new EcomLoginPage(DriverFactory.getDriver());
    EcomDashboardPage ecomDashboardPage=new EcomDashboardPage(DriverFactory.getDriver());
    SoftAssert softAssert=new SoftAssert();
//    @Given("user click on admin button on login page")
//    public void user_click_on_admin_button_on_login_page() {
//        ecomLoginPage.clickOnAdminButton();
//    }

    @When("user enters username as {string} on Ecom login page")
    public void user_enters_username_as_on_ecom_login_page(String uname) {
        ecomLoginPage.enterUserName(uname);
    }

    @When("user enters password as {string}  on Ecom login page")
    public void user_enters_password_as_on_ecom_login_page(String pwd) {
        ecomLoginPage.enterPassword(pwd);
    }

    @And("user click on access dashboard button on login page")
    public void userClickOnAccessDashboardButtonOnLoginPage() throws InterruptedException {
        ecomLoginPage.clickOnAccessDashboardButton(DriverFactory.getDriver());

    }

    @Then("user navigate to dashboard page and validate details")
    public void user_navigate_to_dashboard_page_and_validate_details() throws InterruptedException {
        Thread.sleep(6000);
        String actualPageHeading=ecomDashboardPage.getPageHeading(DriverFactory.getDriver());
        //softAssert.assertEquals(actualPageHeading,"Dashboard Overview");
        ecomDashboardPage.handlePopUp();
        String actualTotalProduct=ecomDashboardPage.getTotalProducts();
        softAssert.assertNotNull(actualTotalProduct,"Actual Total product are null,TC Failed");
        softAssert.assertNotNull(ecomDashboardPage.getLowInStock(),"get LowInstock are null,TC Failed");
        softAssert.assertNotNull(ecomDashboardPage.getTotalOrders(),"Total orders are null,TC Failed");
        ecomDashboardPage.getPendingOrders();
        ecomDashboardPage.getTotalRevenue();
        softAssert.assertAll();

        Reporter.log("User on dashboard page",true);
    }


    @Given("user on ecom application")
    public void userOnEcomApplication() {
      Reporter.log("user on ecom application",true);
        }

    @When("user click on admin button on login page")
    public void userClickOnAdminButtonOnLoginPage() {

        ecomLoginPage.clickOnAdminButton();
         }
}
