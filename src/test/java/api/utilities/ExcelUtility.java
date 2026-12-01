package api.utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFCell;

public class ExcelUtility {

    public FileInputStream fi;
    public FileOutputStream fo;
    public XSSFWorkbook workbook;
    public XSSFSheet sheet;
    public XSSFRow row;
    public XSSFCell cell;
    public CellStyle style;

    String path;

    // Constructor
    public ExcelUtility(String path) {
        this.path = path;
    }

    // Get row count
    public int getRowCount(String sheetName) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        int rowcount = sheet.getLastRowNum();

        workbook.close();
        fi.close();

        return rowcount;
    }

    // Get cell count
    public int getCellCount(String sheetName, int rownum)
            throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);
        row = sheet.getRow(rownum);

        int cellcount = row.getLastCellNum();

        workbook.close();
        fi.close();

        return cellcount;
    }

    // Read cell data
    public String getCellData(String sheetName, int rownum, int colnum)
            throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);
        row = sheet.getRow(rownum);

        cell = (row == null) ? null : row.getCell(colnum);

        DataFormatter formatter = new DataFormatter();

        String data = formatter.formatCellValue(cell);

        workbook.close();
        fi.close();

        return data;
    }

    // Write cell data
    public void setCellData(String sheetName, int rownum, int colnum,
            String data) throws IOException {

        fi = new FileInputStream(path);
        workbook = new XSSFWorkbook(fi);
        sheet = workbook.getSheet(sheetName);

        row = sheet.getRow(rownum);

        if (row == null) {
            row = sheet.createRow(rownum);
        }

        cell = row.getCell(colnum);

        if (cell == null) {
            cell = row.createCell(colnum);
        }

        cell.setCellValue(data);

        fi.close();

        fo = new FileOutputStream(path);
        workbook.write(fo);

        workbook.close();
        fo.close();
    }
}
