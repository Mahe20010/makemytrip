package com.makemytrip.pages;

import com.makemytrip.base.BaseTest;
import com.makemytrip.dataprovider.ExcelDataProvider;
import com.makemytrip.util.DataEntry;
import com.makemytrip.util.TestUtil;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class HolidayPage extends BaseTest {
public HolidayPage(){
    super();
    PageFactory.initElements(driver,this);
}


    @FindBy(xpath = "//div[@class='packageTextContainer']")
    List<WebElement> allCards;
    @FindBy(xpath = "//span[@class='headerIconTextAlignment chNavText darkGreyText'][normalize-space()='Holiday Packages']")
    WebElement holidayBtn;

    @FindBy(xpath = "//p[normalize-space()='OKAY']")
    WebElement okay;
    @FindBy(xpath = "//input[@placeholder='Enter City']")
    WebElement enterFromCity;
    @FindBy(xpath = "//span[@class='appendBottom5 field-label ']")
    WebElement fromCity;
    @FindBy(xpath = "//span[normalize-space()='To City/Country/Category']")
    WebElement toCity;
    @FindBy(xpath = "//input[@placeholder='To']")
    WebElement enterToCity;
    @FindBy(xpath = "//div[@id='departureDate']")
    WebElement departureDrop;
    String departureDate="//div[contains(@aria-label,'%replace%')]//div[contains(@class,'dateInnerCell')]";
    @FindBy(xpath = "//button[@id='search_button']")
    WebElement searchBtn;
    @FindBy(xpath = "//div[@class='select-pax-container pointer ']")
    WebElement roomsGuestsBtn;
    @FindBy(xpath = "//div[contains(@data-testid,'adult-increment-counter')]//*[name()='svg']")
    WebElement adultIncrease;
    @FindBy(xpath = "//div[contains(@data-testid,'child-increment-counter')]//*[name()='svg']")
    WebElement childrenIncrease;
    @FindBy(xpath = "//button[normalize-space()='APPLY']")
    WebElement applyButton;
    @FindBy(xpath = "//ul[@class='font12 darkText childAge-selector-scale']//li[9]")
    WebElement age;

    public void clickOnHolidayButton(){
        holidayBtn.click();
    }
    public void clickonOkay(){
        okay.click();
    }
    public void selectFromCity(){
        fromCity.click();
        enterFromCity.sendKeys("New Delhi");
    }
    public void setToCity(){
        toCity.click();
        enterToCity.sendKeys("Thailand");
    }
    public void setDepartureDate(){

        departureDrop.click();

            TestUtil date=TestUtil.getDepatureAndReturnDate();
            driver.findElement(TestUtil.customXpath(departureDate,TestUtil.depatureDate)).click();

    }
    public void roomsAndGuests(){
        roomsGuestsBtn.click();
        adultIncrease.click();
        childrenIncrease.click();
        age.click();
        //childrenIncrease.click();
        childrenIncrease.click();
        age.click();
        applyButton.click();
    }
    public void search(){
        searchBtn.click();
    }
    @FindBy(xpath ="//div[@class='titleWrapper']" )
    WebElement cardTitle;
    public void getCardsData() throws InterruptedException, IOException {
        TestUtil util=new TestUtil();
        XSSFWorkbook workbook=new XSSFWorkbook();
        XSSFSheet sheet=workbook.createSheet("packages");
        XSSFRow row=sheet.createRow(0);
        row.createCell(0).setCellValue("TiTle");
        row.createCell(1).setCellValue("Speciality");
        row.createCell(2).setCellValue("cost");
        util.loadAllCards();
        System.out.println(allCards.size());
        int i=1;
        DataEntry entry=new DataEntry();
        for(WebElement card:allCards){
       String text= card.findElement(By.xpath(".//div[@class='titleWrapper']")).getText();
       String speciality=card.findElement(By.xpath(".//ul[@class='tripListWrapper']")).getText();
       String cost=card.findElement(By.xpath(".//div[@class='includeItemCard']")).getText();
       System.out.println(text);
       entry.write(sheet,text,speciality,cost,i++);
        }
        // finally write to file
        try (FileOutputStream fos = new FileOutputStream(System.getProperty("user.dir")+"/src/main/resources/Excel/data.xlsx")) {
            workbook.write(fos);
        }

        workbook.close();


    }

    public void validateCards(int index,String title,String Speciality, String cost) throws InterruptedException {
//
//        TestUtil util=new TestUtil();
//        util.loadAllCards();
       WebElement card=allCards.get(index);
            String text= card.findElement(By.xpath(".//div[@class='titleWrapper']")).getText();
            String speciality=card.findElement(By.xpath(".//ul[@class='tripListWrapper']")).getText();
            String expectedcost=card.findElement(By.xpath(".//div[@class='includeItemCard']")).getText();

            System.out.println(text+"/////////"+title);
            System.out.println(speciality+"//////////"+Speciality);
            System.out.println(cost+"////////"+expectedcost);
            Assert.assertEquals(title,text);
            Assert.assertEquals(speciality,Speciality);
            Assert.assertEquals(cost,expectedcost);

    }
}
