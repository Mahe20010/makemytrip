package com.makemytrip.pages;

import com.makemytrip.base.BaseTest;
import com.makemytrip.util.TestUtil;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static com.makemytrip.util.TestUtil.depatureDate;

public class HomePage extends BaseTest {


    @FindBy(xpath = "//span[@class='commonModal__close']")
    WebElement closeAlert;
    @FindBy(xpath = "//a[@class='headerIcons makeFlex hrtlCenter column active']")
    WebElement flightMenu;
    @FindBy(xpath = "//li[@data-cy='roundTrip']/span[1]")
    WebElement roundTrip;
    @FindBy(xpath = "//label[@for='fromCity']/span[1]")
    WebElement FromCity;
    @FindBy(xpath = "//input[@placeholder='From']")
    WebElement EnterFromCity;
    @FindBy(xpath = "//label[@for='toCity']/span[1]")
    WebElement toCity;
    @FindBy(xpath = "//input[@placeholder='To']")
    WebElement enterToCity;
    @FindBy(xpath = "//span[normalize-space()='Departure']")
    WebElement depatureDrop;
    @FindBy(xpath = "//span[normalize-space()='Return']")
    WebElement returnDrop;
    String DepatureDate="//div[@aria-label='%replace%']//div[@class='dateInnerCell']";
    String returnDate="//div[@aria-label='%replace%']//div[@class='dateInnerCell']";
    @FindBy(xpath = "//a[normalize-space()='Search']")
    WebElement search;
    public HomePage(){
        super();
        PageFactory.initElements(driver,this);
    }
    public   void selectFlight(){
        flightMenu.click();
    }
    public void selectRoundTrip(){
        roundTrip.click();
    }
    public void selectDepaturePlace(){
        FromCity.click();
        EnterFromCity.sendKeys(config.getProperty("From"));
        EnterFromCity.sendKeys(Keys.TAB);
    }
    public void clickONclose(){
        closeAlert.click();
    }
    public void selectToPlace(){
        toCity.click();
        enterToCity.sendKeys(config.getProperty("To"));
        enterToCity.sendKeys(Keys.TAB);
    }
    public void setDepatureDate(){
        depatureDrop.click();
        TestUtil date=TestUtil.getDepatureAndReturnDate();
        driver.findElement(TestUtil.customXpath(DepatureDate,TestUtil.depatureDate)).click();
    }
    public void setReturnDate(){
        returnDrop.click();
        TestUtil date=TestUtil.getDepatureAndReturnDate();
        driver.findElement(TestUtil.customXpath(returnDate,TestUtil.returnDate)).click();


    }
public void setSearch(){
        search.click();
}







}
