package com.makemytrip.util;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

public class DataEntry {

    public static void createExcel() throws IOException {
        XSSFWorkbook workbook =new XSSFWorkbook();
        XSSFSheet sheet=workbook.createSheet();
        XSSFRow row=sheet.createRow(0);
        row.createCell(0).setCellValue("TiTle");
        row.createCell(1).setCellValue("Speciality");
        row.createCell(2).setCellValue("cost");
        FileInputStream fis=new FileInputStream(new File(System.getProperty("user.dir")+"/src/main/resources/Excel/data.xlsx"));
        FileOutputStream fos=new FileOutputStream(new File(System.getProperty("user.dir")+"/src/main/resources/Excel/data.xlsx"));
        workbook.write(fos);
    }
//    public static void main(String args[]) throws IOException {
//        createExcel();
//    }
    public void write(XSSFSheet sheet,String title,String speciality,String cost,int i) throws FileNotFoundException {


        XSSFRow row=sheet.createRow(i);
        row.createCell(0).setCellValue(title);
        row.createCell(1).setCellValue(speciality);
        row.createCell(2).setCellValue(cost);


    }

}
