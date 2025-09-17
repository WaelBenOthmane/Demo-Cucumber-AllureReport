package com.e2etests.automation.utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

import java.io.ByteArrayInputStream;

public class TearDown {
    /**
     * This method is used to close browser. This method is called after the
     * invocation of each test method in given class.
     *
     * @throws InterruptedException
     * @After Methods annotated with @After execute after every scenario.
     **/
    @After
    public void quitDriver(Scenario scenario) {

        if (scenario.isFailed()) {
            final byte[] screenshot = ((TakesScreenshot) Setup.getDriver()).getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Failed step", new ByteArrayInputStream(screenshot));
        }
        Setup.getDriver().quit();
    }

}

