package stepDefinitions17;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runners.Suite;

//@RunWith(Cucumber.class)
//@CucumberOptions(
//        features = {
//            "src/test/java/featureFiles" },
//        glue = "stepDefinitions17",
//       tags="@sanity",
//        dryRun = false,
//        plugin = {
//            "pretty",
//            "html:target/HtmlReports/index.html",
//            "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
//        }
//)





@RunWith(Suite.class)
@Suite.SuiteClasses({
	CustomerCreationRunner.class,
	AccountCreationRunner.class,
	LogoutRunner.class
})


public class TestRunner2 {

}
