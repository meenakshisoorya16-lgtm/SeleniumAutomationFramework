package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {
   @Test
    public void testValidLogin(){
        LoginPage loginPage = new LoginPage(driver);
    loginPage.enterusername("admin@yourstore.com");
    loginPage.enterpassword("admin");
    loginPage.clicklogin();
    driver.getTitle();
    System.out.println("Title is:"+ driver.getTitle());
       Assert.assertEquals(driver.getTitle(),"Just a moment...");
    }

}
