package com.makemytrip.pages;

import com.makemytrip.base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPAge extends BaseTest {


    public LoginPAge(){
        super();
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath = "//p[@data-cy='LoginHeaderText']")
    WebElement loginButton;
    @FindBy(xpath = "//input[@placeholder='Enter Mobile Number']")
    WebElement enterNumber;
    @FindBy(xpath = "//span[normalize-space()='Continue123']")
    WebElement continueBtn;

    public void clickOnLoginBtn(){
        loginButton.click();
    }
    public void PhoneNumber(){

        enterNumber.sendKeys("8179561752");
    }
    public void ClickonContinue(){
      //  wait.until(ExpectedConditions.visibilityOf(continueBtn));
     //   wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
        continueBtn.click();
    }


}
