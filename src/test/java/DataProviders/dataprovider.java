package DataProviders;

import org.testng.annotations.DataProvider;

public class dataprovider {

	@DataProvider(name="LoginCreds")
	public Object[][] data(){
		return new Object[][]{

            {"standard_user", "secret_sauce", true},
            {"standard_user", "wrong_pass", false},
            {"locked_out_user", "secret_sauce", false},
            {"", "", false},
            {"problem_user", "secret_sauce", true}
    };
   }
}
