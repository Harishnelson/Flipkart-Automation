package utilities;

import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriter {
    public void writeData(String name, String price, String specs) throws IOException {
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("Mobiles");

        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Mobile Name");
        header.createCell(1).setCellValue("Price");
        header.createCell(2).setCellValue("Specifications");

        Row row = sheet.createRow(1);
        row.createCell(0).setCellValue(name);
        row.createCell(1).setCellValue(price);
        row.createCell(2).setCellValue(specs);

        FileOutputStream fos = new FileOutputStream("MobileData.xlsx");
        wb.write(fos);
        wb.close();
    }
}
