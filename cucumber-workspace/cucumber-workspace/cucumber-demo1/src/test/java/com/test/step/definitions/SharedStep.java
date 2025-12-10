package com.test.step.definitions;

import cucumber.api.java.After;
import cucumber.api.java.Before;

public class SharedStep {

   @Before(order=1)
   public void hookUpBrowser() {
	   System.out.println("Browser is Opening");
   }
   
   @After(order=1)
   public void hookDownBrowser() {
	   System.out.println("Browser is Closing");
   }
   
   @Before(order=1)
   public void hookUpDBConnection() {
	   System.out.println("DB Connection Opened");
   }
   
   @After(order=2)
   public void hookDownDBConnection() {
	   System.out.println("DB Connection Closed");
   }
}
