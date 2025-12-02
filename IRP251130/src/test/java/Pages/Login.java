package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;

public class Login {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@class=\"fa fa-lock\"]")
	private WebElement Loginlink;
	
	@FindBy(xpath="//*[@data-qa=\"login-email\"]")
	private WebElement email;
	
	@FindBy(xpath="//*[@data-qa=\"login-password\"]")
	private WebElement Password;
	
	@FindBy(xpath="//*[@data-qa=\"login-button\"]")
	private WebElement LoginBtn;
	
	
	public void clickLoginLink() {
		
		Loginlink.click();
	}

	public void enterEmail(String Email) {
		
		email.sendKeys(Email);
	}
	
	public void enterPassword(String Pass) {
		
		Password.sendKeys(Pass);
	}
	
	public void clickLogin() {
		
		LoginBtn.click();
	}
	
	public Login(WebDriver driver) {

		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
}
