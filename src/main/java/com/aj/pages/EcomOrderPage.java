package com.aj.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EcomOrderPage {
    @FindBy(xpath = "//a[text()='Orders']")
    private WebElement orderMenu;

    @FindBy(xpath = "//h1[@class='admin-page-title']")
    private WebElement adminPageTitle;

    public EcomOrderPage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public void clickOnOrderMenu() {
        orderMenu.click();
        System.out.println("Clicking on Order Menu");

    }
public String getAdminPageTitle() {
        String actualAdminPageTitle = adminPageTitle.getText();
        System.out.println("Admin Page Title: " + actualAdminPageTitle);
        return actualAdminPageTitle;
    }

}
