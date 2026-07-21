package com.aj.driverFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import javax.sound.midi.Soundbank;

public class DriverFactory {
    static WebDriver driver;
    public static void setBrowser(String name) {
        System.out.println("Inside setBrowser");
        try {
            if (name.equals("chrome")) {
                driver = new ChromeDriver();
                System.out.println("driver initialized"+driver);
            } else if (name.equals("edge")) {
                driver = new EdgeDriver();

            } else {
                System.out.println("no browser available..");
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();

        }
    }
    public static WebDriver getDriver()
    {
        return driver;
    }
}
