package com.aj.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = {"src/test/resources/Features"},
        glue = {"com.aj.stepdefinations","com.aj.hooks"},
        publish = true,
        plugin = {"pretty"}
)
public class Runner extends AbstractTestNGCucumberTests {
}
