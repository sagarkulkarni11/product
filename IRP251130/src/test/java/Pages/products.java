package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class products {
	
	@FindBy(xpath = "//*[@href=\"/products\"]")
	private WebElement product;
	
	@FindBy(xpath="//*[@id=\"search_product\"]")
	private WebElement searchProduct;
	
	@FindBy(id="submit_search")
	private WebElement submit;

	private WebDriver driver;
	

	public void ClickProduct() {
		
		product.click();
	}
	
	public void SeachProduct(String productname) {
		
		searchProduct.sendKeys(productname);
	}
	
	public void clickSubmit() {
		
		submit.click();
	}
	
	public products(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	
}
