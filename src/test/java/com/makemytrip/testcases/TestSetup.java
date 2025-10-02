package com.makemytrip.testcases;

import com.makemytrip.base.BaseTest;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.io.IOException;

public class TestSetup extends BaseTest {

    @BeforeSuite
    public void setUp() throws IOException {
        readPropertyFile();
        driverInitialization();
setExtentReports();
    }
    @AfterSuite
    public void tearDown(){
        extentReports.flush();
       // driver.quit();
    }
}
