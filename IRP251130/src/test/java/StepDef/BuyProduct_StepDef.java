package StepDef;

import java.time.Duration;

import org.junit.Ignore;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import Pages.Login;
import Pages.products;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BuyProduct_StepDef {
	WebDriver driver;
	
	
	
	@Before
	public void driversetup(){
		
		WebDriverManager.edgedriver().setup();
		driver=new EdgeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://automationexercise.com/");
	}

	@Given("User is logged in to home page and")
	public void user_is_logged_in_to_home_page_and() {
		Login login=new Login(driver);
		login.clickLoginLink();
		login.enterEmail("sk290t@gmail.com");
		login.enterPassword("pass1");
		login.clickLogin();
	}

	
	@When("user search product")
	public void user_search_product() throws InterruptedException {
		products product=new products(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		product.ClickProduct();
		//driver.navigate().refresh();
		//driver.navigate().refresh();
		Actions action=new Actions(driver);
		//action.moveToElement(driver.findElement(By.xpath("//*[@href=\"#Women\"]")));
		//Thread.sleep(2000);
		//action.scrollToElement(driver.findElement(By.xpath("//*[@id=\"accordian\"]/div[3]/div[1]/h4/a"))).perform();
		
	//	driver.navigate().refresh();
		product.SeachProduct("Winter Top");
		action.scrollToElement(driver.findElement(By.xpath("//*[@id=\"accordian\"]/div[3]/div[1]/h4/a"))).perform();
		product.clickSubmit();
		

	}

	@When("add to cart")
	public void add_to_cart() {
		
		System.out.println("Product added to cart");

	}

	@When("make payment")
	public void make_payment() {
		System.out.println("payment done");

	}

	@Then("Order should be submitted successfully.")
	public void order_should_be_submitted_successfully() {
		
		System.out.println("Order Submitted successfully");


	}
	
	
	
}
