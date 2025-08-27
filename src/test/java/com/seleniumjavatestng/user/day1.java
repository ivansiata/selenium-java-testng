package com.seleniumjavatestng.user;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day1 {
  @BeforeSuite
  public void BeforeSuite(){
    System.out.println("BeforeSuite");
  }
  
  @AfterSuite
  public void AfterSuite(){
    System.out.println("AfterSuite");
  }

  @AfterTest
  public void LastExecution(){
    System.out.println("LastExecution");
  }

  @Test(groups = {"Smoke"})
  public void Demo(){
    System.out.println("Demo");
  }

  @Parameters({"URL","APIKey"})
  @Test
  public void Demo2(String urlname, String apikey){
    System.out.println("Demo2");
    Assert.assertTrue(true);
    System.out.println(urlname);
    System.out.println(apikey);
  }
}
