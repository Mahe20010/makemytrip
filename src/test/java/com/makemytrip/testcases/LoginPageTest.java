package com.makemytrip.testcases;

import com.aventstack.extentreports.Status;
import com.makemytrip.base.BaseTest;
import com.makemytrip.pages.HomePage;
import com.makemytrip.pages.LoginPAge;
import org.testng.annotations.Test;

import java.util.Base64;

public class LoginPageTest extends BaseTest {

    @Test
    public void login(){

        test=extentReports.createTest("Login test");
        HomePage home=new HomePage();
        LoginPAge loginpage=new LoginPAge();
        home.clickONclose();
        loginpage.clickOnLoginBtn();
        test.log(Status.INFO,"clicked on login button");
        loginpage.PhoneNumber();
        test.log(Status.INFO,"Phone number entered");
        loginpage.ClickonContinue();
        test.log(Status.INFO,"clicked on continue button");

    }
}
