package com.aj.pages;

import com.aj.Utils.Utility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EcomLoginPage {
    //variables
    @FindBy(id = "tab-admin")
    private WebElement adminButton;

    @FindBy(id="admin-username")
    private WebElement userNameField;

    @FindBy(id="admin-password")
    private WebElement passwordField;

    @FindBy(id="btn-admin-signin")
    private WebElement accessDashboardButton;
    //constructor

    public EcomLoginPage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    //methods
    public void clickOnAdminButton()
    {
        adminButton.click();
        System.out.println("clicking on Admin Tab...");
    }

    public void enterUserName(String uname)
    {
        userNameField.sendKeys(uname);
        System.out.println("Entering username...");
    }

    public void enterPassword(String pwd)
    {
        passwordField.sendKeys(pwd);
        System.out.println("Entering password...");
    }

    public void clickOnAccessDashboardButton(WebDriver driver) throws InterruptedException {
        Thread.sleep(1000);
        Utility.scrollByAmount(driver);
        accessDashboardButton.click();


        System.out.println("clicking on Acessdashboard button...");
    }


}
