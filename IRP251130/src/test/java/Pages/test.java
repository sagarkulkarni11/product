package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver= new EdgeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("https://automationexercise.com/products");
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//*[@href=\"#Women\"]")));
	}

}
