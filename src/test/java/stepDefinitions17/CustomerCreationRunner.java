package stepDefinitions17;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
	    features = "src/test/java/featureFiles/NewCustomerCreateTableData.feature",
	          glue = "stepDefinitions17",
	          tags="@sanity",
	           dryRun = false,
	           plugin = {
	               "pretty",
	               "html:target/HtmlReports/index.html",
	               "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
	           }
	)


public class CustomerCreationRunner {

}
