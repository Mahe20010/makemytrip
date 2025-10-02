package com.makemytrip.dataprovider;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ExcelDataProvider {

    @DataProvider(name = "DataCard")
    public Object[][] readExcel() throws IOException {

        String path=System.getProperty("user.dir")+"/src/main/resources/Excel/data.xlsx";
        FileInputStream fis=new FileInputStream(path);
        XSSFWorkbook workbook=new XSSFWorkbook(fis);
        XSSFSheet sheet=workbook.getSheetAt(0);
        XSSFRow row=sheet.getRow(1);

        int rows=sheet.getPhysicalNumberOfRows();
        int col=row.getPhysicalNumberOfCells();
        Object[][] data= new Object[rows-1][col+1];
        for(int i=1;i<rows;i++){
            XSSFRow ro=sheet.getRow(i);

            for (int j=0;j<col;j++){
                String cell=ro.getCell(j).getStringCellValue();
                data[i-1][j]=cell;

            }
data[i-1][col]=i-1;
        }
        workbook.close();
        fis.close();
        return data;
    }
}
