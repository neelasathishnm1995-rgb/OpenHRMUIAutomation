package com.qa.openhrm.test;

import com.qa.openhrm.base.BaseTest;
import com.qa.openhrm.constants.AppConstants;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ResultsPageTest extends BaseTest {

    @Test
    public void searchResultsTest() {

        loginpage.doLogin(prop.getProperty("username"),prop.getProperty("password"));
        String actresult=resultsPage.doSearch("dashboard");
        Assert.assertEquals(actresult, AppConstants.SEARCH_RESULTS);
    }
}
