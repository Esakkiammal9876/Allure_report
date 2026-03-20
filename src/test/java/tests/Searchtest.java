package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

public class Searchtest extends BaseTest{

    @Test
    @Description("Verify Google search functionality")
    @Severity(SeverityLevel.NORMAL)
    @Feature("Search Feature")
    @Story("User searches in Google")
    public void verifyGoogleSearch() throws InterruptedException {

        // Open Google
        driver.get("https://www.google.com");

        // Enter search text
        driver.findElement(By.name("q")).sendKeys("Selenium WebDriver");

        Thread.sleep(2000);

        // Verify title contains search keyword
        Assert.assertTrue(driver.getTitle().contains("Google"));
    }

}
