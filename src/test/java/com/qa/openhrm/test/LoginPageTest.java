package com.qa.openhrm.test;

import com.qa.openhrm.base.BaseTest;
import com.qa.openhrm.constants.AppConstants;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {


    @Test(priority = Short.MAX_VALUE)
    public void loginValidTest()
    {
        String actitle=loginpage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
        Assert.assertEquals(actitle,AppConstants.HOME_PAGE_TITLE);

    }
    @Test
    public void loginInValidTest()
    {
        String actitle=loginpage.doInvalidLogin(prop.getProperty("invalidusername"),prop.getProperty("invalidpassword"));
        Assert.assertEquals(actitle,AppConstants.LOGIN_PAGE_ERROR);

    }
}
