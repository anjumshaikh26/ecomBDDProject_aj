package com.aj.hooks;

import com.aj.Utils.Utility;
import com.aj.driverFactory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Reporter;

import java.io.IOException;
import java.time.Duration;

public class Hooks {
    @Before
    public void launchBrowser() throws IOException {
        String b=Utility.readfromPropertiesFile("browser");
        DriverFactory.setBrowser(b);
        //Reporter.log("getting browser ",true);
        System.out.println("getting browser"+b);

        String u=Utility.readfromPropertiesFile("url");
        DriverFactory.getDriver().get(u);
        Reporter.log("taking url",true);
        System.out.println("taking url"+u);

        DriverFactory.getDriver().manage().window().maximize();
        Reporter.log("maximize browser",true);

        DriverFactory.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        Reporter.log("application launch");
        System.out.println("application launch");

    }

    @After(order=1)
    public void closeBrowser() throws InterruptedException {
        Thread.sleep(6000);
        DriverFactory.getDriver().close();
        System.out.println("closing browser");
    }

    @After(order=2)
    public void takeScreenshot(Scenario scenario)
    {

            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
            System.out.println("capturing screenshot");

    }




}
