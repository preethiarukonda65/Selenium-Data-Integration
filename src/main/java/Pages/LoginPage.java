package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.WaitUtils;



public class LoginPage {
	
	WebDriver driver;
	WaitUtils wait;

    @FindBy(id = "user-name")
    WebElement username;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(id = "login-button")
    WebElement loginBtn;

    @FindBy(css = "h3[data-test='error']")
    WebElement errorMsg;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait= new WaitUtils(driver);
        //System.out.println("Driver in page: " + driver);
    }

    public void login(String user, String pass) {
        username.sendKeys(user);
        password.sendKeys(pass);
        wait.ElementToBeClickable(loginBtn);
        loginBtn.click();
    }

    public String getErrorMessage() {
    	wait.ElementTobeVisible(errorMsg);
        return errorMsg.getText();
    }
    public void clickLoginButton() {
    	wait.ElementToBeClickable(loginBtn);
    	loginBtn.click();
    }

}
