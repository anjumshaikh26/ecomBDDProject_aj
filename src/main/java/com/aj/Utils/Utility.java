package com.aj.Utils;

import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Utility {
    public static void ScrollInto(WebDriver driver, WebElement element)
    {
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true)",element);
        System.out.println("Scrolling");
    }

    public static String ReadFromExcelsheet(int row,int cell) throws IOException {
        FileInputStream file=new FileInputStream("D:\\Software Testing\\Test.xlsx");
      return  WorkbookFactory.create(file).getSheet("Sheet6").getRow(row).getCell(cell).getStringCellValue();
    }

    public static void ScrollByAction(WebDriver driver,WebElement element)
    {
        Actions actions=new Actions(driver);
        //actions.scrollByAmount(500,800).perform();
        actions.scrollToElement(element);
    }

    public static String readfromPropertiesFile(String name) throws IOException {

        String projectpath=System.getProperty("user.dir");
        //System.out.println(projectpath+ "/src/main/resources/config.properties");
        FileInputStream myfile=new FileInputStream(projectpath+"/src/main/resources/config.properties");

        //FileInputStream fis = new FileInputStream(projectpath+ "/src/main/resources/config.properties");
        Properties properties=new Properties();
        properties.load(myfile);
        return properties.getProperty(name);


    }

    public static void scrollByAmount(WebDriver driver)
    {
        Actions actions=new Actions(driver);
        actions.scrollByAmount(100,300).perform();
        System.out.println("scroll by amount..");
    }


    public static void scrollByAmount(WebDriver driver, int i, int i1) {
        Actions actions=new Actions(driver);
        actions.scrollByAmount(i, i1).perform();
        System.out.println("scroll by amount..");
    }

    public static void zoomOut(WebDriver driver)
    {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.body.style.zoom='80%'");
        System.out.println("zoom Out page");
    }

}
