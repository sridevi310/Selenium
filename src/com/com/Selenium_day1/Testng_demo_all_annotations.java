package com.Selenium_day1;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class Testng_demo_all_annotations {
  @Test
  public void f() {
	  System.out.println("====i m in login_with_valid_data()====");

  }
  @BeforeMethod
  public void beforeMethod() {
	  System.out.println("====i am in @BeforeMethod====");
	  
  }

  @AfterMethod
  public void afterMethod() {
	  System.out.println("====i am in @AfterMethod====");
	  

  }

  @BeforeClass
  public void beforeClass() {
	  System.out.println("====i am in @BeforeClass====");

  }

  @AfterClass
  public void afterClass() {
	  System.out.println("====i am in @AfterClass ====");

  }

  @BeforeTest
  public void beforeTest() {
	  System.out.println("====i am in @BeforeTest and after suit ====");

  }

  @AfterTest
  public void afterTest() {
	  System.out.println("====i am in @AfterTest and before suit ====");

  }

  @BeforeSuite
  public void beforeSuite() {
	  System.out.println("====i am in @beforesuite and aftersuite  ====");

  }

  @AfterSuite
  public void afterSuite() {
	  System.out.println("====i am in @AfterSuite ====");

  }

}
