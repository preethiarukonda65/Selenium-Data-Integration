package DataProviders;

import java.io.IOException;

import org.testng.annotations.DataProvider;

import Utilities.ExcelUtils;

public class ExcelDataProvider {
	@DataProvider(name = "loginData")
    public Object[][] loginData() throws IOException {

        return ExcelUtils.getTestData("testData1.xlsx", "Sheet1");
    }
}
