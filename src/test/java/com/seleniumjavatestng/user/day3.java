package com.seleniumjavatestng.user;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class day3 {
  @BeforeClass
  public void BeforeClass(){
    System.out.println("BeforeClass");
  }

  @AfterClass
  public void AfterClass(){
    System.out.println("AfterClass");
  }
  
  @Parameters({"URL"})
  @Test(groups = {"Smoke"})
  public void WebLoginDay3(String urlname){
    // selenium
    System.out.println("WebLoginDay3");
    System.out.println(urlname);
  }

  @Test
  public void WebLogoutDay3(){
    // selenium
    System.out.println("WebLogoutDay3");
  }

  @Test
  public void MobileLoginDay3(){
    // appium
    System.out.println("MobileLoginDay3");
  }

  @Test(dataProvider = "getData")
  public void MobileLogoutDay3(String username, String password){
    // appium
    System.out.println("MobileLogoutDay3");
    System.out.println(username);
    System.out.println(password);
  }

  @Test
  public void WebLoan(){
    // appium
    System.out.println("MobileLoan");
  }

  @Test(dependsOnMethods = {"WebLogoutDay3", "WebLoan"})
  public void ApiLoginDay3(){
    // rest api
    System.out.println("ApiLoginDay3");
  }

  @DataProvider
  public Object[][] getData(){
    Object[][] data = new Object[3][2];
    data[0][0] = "firstusername";
    data[0][1] = "firstpassword";
    data[1][0] = "secondusername";
    data[1][1] = "secondpassword";
    data[2][0] = "thirdusername";
    data[2][1] = "thirdpassword";

    return data;
  }
}
