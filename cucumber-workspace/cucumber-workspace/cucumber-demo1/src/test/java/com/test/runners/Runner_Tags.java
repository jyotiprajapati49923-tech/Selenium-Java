package com.test.runners;

import java.io.File;

import org.junit.AfterClass;
import org.junit.runner.RunWith;

import com.cucumber.listener.Reporter;

import cucumber.api.CucumberOptions;
import cucumber.api.java.en.Given;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "Features/Demo04_Tags.feature", 
		glue="com.test"
		//,tags= {"@SmokeTest"}     
		//,tags= {"~@SmokeTest"}               //NOT 
		//,tags= {"@SmokeTest","@SystemTest"}  //AND
		,tags= {"@SmokeTest,@SystemTest"}      //OR
		,monochrome=true
		//,plugin= {"pretty","html:target/cucumber-reports"}
		//,plugin= {"json:target/cucumber-reports/report.json"}
		//,plugin= {"pretty","junit:target/cucumber-reports/report-xml-format.xml"}
		//,plugin="usage"
		,plugin= {"pretty","com.cucumber.listener.ExtentCucumberFormatter:target/report.html"}
)
public class Runner_Tags {

	@AfterClass
	public static void generateReport() {
		Reporter.loadXMLConfig(new File("src/test/resources/config.xml"));
		Reporter.setSystemInfo("user", System.getProperty("user.name"));
		Reporter.setSystemInfo("os", "Window 11");
		Reporter.setTestRunnerOutput("I am learning to generate extent report using cucumber");
	}
	
}
