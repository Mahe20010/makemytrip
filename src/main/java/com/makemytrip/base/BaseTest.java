package com.makemytrip.base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import java.util.Properties;

public class BaseTest {
    public static Properties config;
    public static WebDriver driver;
public static  WebDriverWait wait;
    public static ExtentSparkReporter htmlReporter;
    public static ExtentReports extentReports;
    public static ExtentTest test;
    public static ExtentTest childTest;
    public void driverInitialization(){

        driver=new ChromeDriver();
        driver.get(config.getProperty("url"));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Integer.parseInt(config.getProperty("pageloadTime"))));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        wait=new WebDriverWait(driver,Duration.ofSeconds(20));
    }

    public void readPropertyFile() throws IOException {
        FileInputStream fis=new FileInputStream("E:/makemytrip1/src/main/resources/Property/config.properties");
        config=new Properties();
        config.load(fis);

    }
    public void setExtentReports(){
        htmlReporter =new ExtentSparkReporter(System.getProperty("user.dir")+"//extentReports//MakemyTrip.html");

        htmlReporter.config().setDocumentTitle("MakeMyTrip Automation Report");
        htmlReporter.config().setReportName("Functional Testing");
        htmlReporter.config().setTheme(Theme.DARK);

//System.out.println(htmlReporter.getFile());
        extentReports=new ExtentReports();
        extentReports.attachReporter(htmlReporter);
        extentReports.setSystemInfo("Host Name","LocalHost");
System.out.println("reports");
    }
}
