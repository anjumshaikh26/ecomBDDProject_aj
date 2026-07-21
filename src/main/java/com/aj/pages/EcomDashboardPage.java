package com.aj.pages;

import com.aj.Utils.Utility;
import com.aj.driverFactory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EcomDashboardPage {
    @FindBy(xpath = "//h1[contains(text(),'Dashboard Overview')]")
    private WebElement dashboardHeading;

    @FindBy(xpath = "(//div[@class='stat-value'])[1]")
    private WebElement totalProducts;

    @FindBy(xpath = "(//div[@class='stat-value'])[2]")
    private WebElement totalOrders;

    @FindBy(xpath = "(//div[@class='stat-value'])[3]")
    private WebElement lowStockItems;

    @FindBy(xpath = "(//div[@class='stat-value'])[4]")
    private WebElement pendingOrders;

    @FindBy(xpath = "(//div[@class='stat-value'])[5]")
    private WebElement totalRevenue;

    @FindBy(xpath="(//div[@class='stat-value'])[6]")
    private WebElement backOrders;

    @FindBy(xpath="(//div[@class='stat-value'])[7]")
    private WebElement confirmed;

    @FindBy(xpath="(//div[@class='stat-value'])[8]")
    private WebElement processing;

    @FindBy(xpath="(//div[@class='stat-value'])[9]")
    private WebElement inTransit;

    @FindBy(xpath="(//div[@class='stat-value'])[10]")
    private WebElement delivered;


    @FindBy(xpath="//button[@title='Dismiss']")
    private WebElement popUpCloseBtn;



    public EcomDashboardPage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }

    public String getPageHeading(WebDriver driver)
    {
        Utility.ScrollInto(DriverFactory.getDriver(),dashboardHeading);
         String pageHeading=dashboardHeading.getText();
        System.out.println("page heading:"+pageHeading);
        return pageHeading;
    }

    public String getTotalProducts()
    {
         String actualTotalProducts =totalProducts.getText();
        System.out.println("Total Products="+actualTotalProducts);
        return actualTotalProducts;
    }

    public String getTotalOrders()
    {
       String actualTotalOrders=totalOrders.getText();
        System.out.println("Total Orders="+actualTotalOrders);
        return actualTotalOrders;
    }

    public String getLowInStock()
    {
        String actualLowInStock=lowStockItems.getText();
        System.out.println("Total Low In Stock="+actualLowInStock);
        return actualLowInStock;
    }

    public String getPendingOrders()
    {
        String  actualPendingOrders=pendingOrders.getText();
        System.out.println("Total Pending Orders="+actualPendingOrders);
        return actualPendingOrders;
    }

    public String getBackOrders()
    {
        String actualBackOrders=backOrders.getText();
        System.out.println("Total Backorders="+actualBackOrders);
        return actualBackOrders;
    }

    public String getTotalRevenue()
    {
        String actualtotalRevenue=totalRevenue.getText();
        System.out.println("Total Revenue="+actualtotalRevenue);
        return  actualtotalRevenue;

    }

    public String getBackorder()
    {
        String actualBackorder=backOrders.getText();
        System.out.println("Backorders="+actualBackorder);
        return actualBackorder;
    }

    public String getConfirmed()
    {
        String actualconfirmOrder=confirmed.getText();
        System.out.println("Actual confirmed order="+actualconfirmOrder);
        return actualconfirmOrder;
    }

    public String getProcessing()
    {
        String actualgetProcessing=processing.getText();
        System.out.println("Getprocessing="+actualgetProcessing);
        return actualgetProcessing;
    }

    public String getInTransit()
    {
        String actualIntransit=inTransit.getText();
        System.out.println("In Transit="+actualIntransit);
        return actualIntransit;
    }

    public String getDelivered()
    {
        String actualdeliverd=delivered.getText();
        System.out.println("Delivered="+actualdeliverd);
        return actualdeliverd;
    }



    public void handlePopUp()
    {
        DriverFactory.getDriver().manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(5));
       if(popUpCloseBtn.isDisplayed())
       {
           popUpCloseBtn.click();
           System.out.println("closing popup");
       }else {
           System.out.println("No pop found");
       }
    }









}
