package runners;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
		features= {"Features/Demo05_ATMCashWithdraw.feature"}
		,glue= {"step.definition"}
		,monochrome=true
		,plugin= {"pretty"}		
)
public class RunnerATMCashWithdraw {

}
