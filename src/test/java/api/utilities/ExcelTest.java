package api.utilities;

import java.io.IOException;

public class ExcelTest {

    public static void main(String[] args) throws IOException {

        String path = System.getProperty("user.dir")
                + "/test_data/Userdata.xlsx";

        ExcelUtility xl = new ExcelUtility(path);

        System.out.println("Row count: "
                + xl.getRowCount("Sheet1"));

        System.out.println("Column count: "
                + xl.getCellCount("Sheet1", 0));

        System.out.println("Cell data: "
                + xl.getCellData("Sheet1", 1, 2));
    }
}