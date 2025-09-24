package Models;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class LoginData {

	 @FindBy(id = "username") private WebElement username;
	    @FindBy(id = "password") private WebElement password;
	    @FindBy(id = "loginBtn") private WebElement loginBtn;

	    public LoginData(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }

	    public void login(String user, String pass) {
	        username.sendKeys(user);
	        password.sendKeys(pass);
	        loginBtn.click();
	    }
	
}
