package com.test.step.definitions;

import cucumber.api.java.Before;

public class SharedStepsWithTags {
	
	@Before(value="@SmokeTest")
	public void smopkeSetup() {
		System.out.println("Smoke setup happend...");
	}
	
	@Before(value="@SystemTest")
	public void systemSetup() {
		System.out.println("System setup happend...");
	}

}
