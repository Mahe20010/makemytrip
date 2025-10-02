package com.makemytrip.testcases;

import com.makemytrip.base.BaseTest;
import com.makemytrip.dataprovider.ExcelDataProvider;
import com.makemytrip.pages.HolidayPage;
import com.makemytrip.pages.HomePage;
import org.testng.annotations.Test;

import java.io.FileNotFoundException;
import java.io.IOException;

public class HolidayPageTest extends BaseTest {

    @Test
    public void loadCards( ) throws IOException, InterruptedException {

        HomePage home=new HomePage();
        home.clickONclose();
        HolidayPage holidayPage=new HolidayPage();
        holidayPage.clickOnHolidayButton();;
        holidayPage.clickonOkay();
        holidayPage.selectFromCity();
        holidayPage.setToCity();
        holidayPage.setDepartureDate();
        holidayPage.roomsAndGuests();
        holidayPage.search();
        holidayPage.getCardsData();
      //  holidayPage.validateCards(index,expectedTitle, expectedSpeciality,expectedCost);
    }
    @Test(dataProviderClass = ExcelDataProvider.class, dataProvider = "DataCard")
    public void validateCardsFromExcel(String expectedTitle, String expectedSpeciality, String expectedCost, int index) throws InterruptedException {
        HolidayPage holidayPage=new HolidayPage();
        holidayPage.validateCards(index, expectedTitle, expectedSpeciality, expectedCost);
    }

}
