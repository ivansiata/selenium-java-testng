package com.seleniumjavatestng.user;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day2 {

  @BeforeTest
  public void Preresequite(){
    System.out.println("Preresequite");
  }

  @BeforeMethod
  public void BeforeCases(){
    System.out.println("BeforeCases");
  }

  @AfterMethod
  public void AfterCases(){
    System.out.println("AfterCases");
  }
  
  @Test(groups = {"Smoke"})
  public void WebLoginDay2(){
    // selenium
    System.out.println("WebLoginDay2");
  }

  @Test
  public void MobileLoginDay2(){
    // appium
    System.out.println("MobileLoginDay2");
  }

  @Test
  public void ApiLoginDay2(){
    // rest api
    System.out.println("ApiLoginDay2");
  }
}
