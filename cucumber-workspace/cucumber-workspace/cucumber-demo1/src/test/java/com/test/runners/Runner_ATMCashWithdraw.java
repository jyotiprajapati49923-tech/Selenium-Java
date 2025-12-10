package com.test.runners;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "Features/Demo02_ATMCashWithDraw.feature",
		glue="com.step.definitions"
		)
public class Runner_ATMCashWithdraw {

}
