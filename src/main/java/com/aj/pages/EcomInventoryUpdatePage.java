package com.aj.pages;

import com.aj.Utils.Utility;
import com.aj.driverFactory.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class EcomInventoryUpdatePage {
    @FindBy(xpath = "//a[text()='Inventory Update']")
    private WebElement inventoryUpdateLink;

    @FindBy(xpath = "//table[@class='admin-table']//thead//tr//th")
    private List<WebElement> inventoryUpdateTableHeader;

    @FindBy(xpath = "//table[@class='admin-table']//tbody//tr")
    private List<WebElement> inventoryUpdateTableCell;

    public EcomInventoryUpdatePage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);

    }


    public void clickOnInventoryUpdateLink() {
        inventoryUpdateLink.click();
        System.out.println("Clicking on Inventory Update link");
        Utility.scrollByAmount(DriverFactory.getDriver(),100,300);

    }

    public String getInventoryUpdateTableHeader() {
        String actualInventoryUpdateTableHeader = "";
        System.out.println("Inventory Update Table Header: ");
        Utility.ScrollInto(DriverFactory.getDriver(),inventoryUpdateTableHeader.get(0));
        for(WebElement thead:inventoryUpdateTableHeader)
        {
            actualInventoryUpdateTableHeader = thead.getText();
            System.out.print("\t"+actualInventoryUpdateTableHeader);

        }
        System.out.println("");
        return actualInventoryUpdateTableHeader;
    }

    public void getInventoryTableData() {
          int count = 0;
          for (WebElement row : inventoryUpdateTableCell) {
              if (count == 5) {
                  break;
              }
                List<WebElement> cols = row.findElements(By.tagName("td"));


                for (WebElement col : cols) {
                    if (col.getText().isEmpty()) {
                        System.out.print("*" + "\t");
                        continue;
                    }
                    System.out.print(col.getText() + "\t");
                }

                System.out.println(); // after one row is completed
           count++;
          }
        }
    //}

}
