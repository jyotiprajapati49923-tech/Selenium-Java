package runners;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
		features= {"src/test/resources/features"}
	    ,plugin= {"html:target"}
		,glue = {"stepdefinitions"}
		
)
public class RunnerGoogleSearch {

}
