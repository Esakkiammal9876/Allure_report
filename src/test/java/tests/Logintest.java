package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

public class Logintest extends BaseTest{
	
	@Test
    @Description("Verify Google page title")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Login Feature")
    public void verifyTitle() {

        driver.get("https://www.google.com");

        String title = driver.getTitle();

        Assert.assertTrue(title.contains("Google"));
    }

}
