package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		
	features="features/ShopProduct.feature",
	glue="StepDef",
	plugin= {
			"pretty",
			"html:target/HtmlReports/report.html"
	}
	)
public class TestRunner_Product {

	

}
