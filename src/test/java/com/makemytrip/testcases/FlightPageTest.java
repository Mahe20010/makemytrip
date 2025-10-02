package com.makemytrip.testcases;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.makemytrip.base.BaseTest;
import com.makemytrip.pages.HomePage;
import org.testng.annotations.Test;

public class FlightPageTest extends BaseTest {
//public ExtentTest test;
    @Test
    public void searchFlight(){
        test=extentReports.createTest("Search for flight");
        HomePage home=new HomePage();
        home.clickONclose();
        test.log(Status.INFO,"Alert closed");
        home.selectFlight();
        test.log(Status.INFO,"Clicked on Flight Menu");
        home.selectRoundTrip();
        test.log(Status.INFO,"Clicked on Round Trip Button");
        home.selectDepaturePlace();
        test.log(Status.INFO,"Entered Departure place");
        home.selectToPlace();
        test.log(Status.INFO,"Entered to Place");
        home.setDepatureDate();
        test.log(Status.INFO,"Entered Departure Date");
        home.setReturnDate();
        test.log(Status.INFO,"Entered return date");
        home.setSearch();
        test.log(Status.INFO,"Clicked on search");
    }
}
