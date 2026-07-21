package com.aj.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EcomProductPage {
    @FindBy(xpath = "//a[text()='Products']")
    private WebElement productMenu;

    @FindBy(xpath = "(//div[@class='stat-value'])[1]")
    private WebElement totalProduct;

    @FindBy(xpath = "(//div[@class='stat-value'])[2]")
    private WebElement inStock;

    @FindBy(xpath = "(//div[@class='stat-value'])[3]")
    private WebElement lowStock;

    @FindBy(xpath = "(//div[@class='stat-value'])[4]")
    private WebElement outOfStock;


    public EcomProductPage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public void clickonProductMenu()
    {
        productMenu.click();
        System.out.println("clicking on product menu");
    }

    public String getTotalProduct()
    {
        String actualTotalProduct=totalProduct.getText();
        System.out.println("Total product:"+actualTotalProduct);
        return actualTotalProduct;
    }

    public String getInStock()
    {
        String actualInstock=inStock.getText();
        System.out.println("Total InStock:"+actualInstock);
        return actualInstock;
    }

    public String getLowInStock()
    {
        String actualLowStock=lowStock.getText();
        System.out.println("Total Low Stock:"+actualLowStock);
        return actualLowStock;
    }

    public String getOutOfStock()
    {
        String actualOutOfStock=outOfStock.getText();
        System.out.println("Total Out Of Stock:"+actualOutOfStock);
        return actualOutOfStock;
    }
}
