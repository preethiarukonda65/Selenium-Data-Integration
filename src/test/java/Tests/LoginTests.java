package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import DataProviders.ExcelDataProvider;
import DataProviders.dataprovider;
import Pages.LoginPage;
import Utilities.configReader;

public class LoginTests extends BaseTest {
	

	@Test(dataProvider="loginData", dataProviderClass = ExcelDataProvider.class)
	public void testLogin(String un,String pswd,boolean res) {
		LoginPage login = new LoginPage(driver);

        login.login(un,pswd);
        
        //below code is to read creds from config.properties file
        /*login.login(

                configReader.getProperty("username"),

                configReader.getProperty("password"));*/
Assert.assertEquals(driver.getCurrentUrl().contains("inventory"), res);
      //  Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));

    
	}
	
}
