package com.makemytrip.util;

import com.makemytrip.base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class TestUtil extends BaseTest {

    public static  String depatureDate;
    public static String returnDate;
    public static TestUtil getDepatureAndReturnDate(){
        TestUtil date=new TestUtil();
        Calendar cal=Calendar.getInstance();
        cal.add(Calendar.DATE,1);
       String[] dateArr= cal.getTime().toString().split(" ");
        TestUtil.depatureDate=dateArr[0]+" "+dateArr[1]+" "+dateArr[2]+" "+dateArr[5];
        cal.add(Calendar.DATE,2);
        dateArr=cal.getTime().toString().split(" ");
        TestUtil.returnDate=dateArr[0]+" "+dateArr[1]+" "+dateArr[2]+" "+dateArr[5];



        return date;
    }
    public static By customXpath(String xpath,String param){
        String rawpath=xpath.replaceAll("%replace%",param);
        return By.xpath(rawpath);
    }
    public static String getScreenShot(){
        String currentTime=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
        File source=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        String destination=System.getProperty("user.dir")+"\\src\\main\\resources\\screenshots\\"+currentTime+".png";
        try {
            FileHandler.copy(source,new File(destination));
        } catch (IOException e) {
           System.out.println("Faled to take the screenshot"+e.getMessage());
        }
        return destination;
    }
    public void loadAllCards() throws InterruptedException {


        JavascriptExecutor js=(JavascriptExecutor) driver;
        long lastHeight=(long)js.executeScript("return document.body.scrollHeight");
        Thread.sleep(2000);
        while (true){

            js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

            Thread.sleep(10000);
            long newHeight=(long) js.executeScript("return document.body.scrollHeight");
            if(newHeight==lastHeight){
                break;
            }
            lastHeight=newHeight;
        }

    }
}
