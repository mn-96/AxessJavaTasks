package testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;

@CucumberOptions(
		
		features= {"src/test/resources/featureFiles/employeecreation.feature"},
		dryRun=false,
		glue={"stepDefinition","hooks"},
		snippets=SnippetType.CAMELCASE,
		monochrome=true,
//		plugin= {"pretty",
//				"html:reports/cucumber-employeecreation_report.html",
//				"json:reports/employeecreation_result.json",
//				"junit:reports/employeecreation_result.xml"
//		}
		plugin= {"pretty","com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
		)

public class RunnerClass extends AbstractTestNGCucumberTests{

}
