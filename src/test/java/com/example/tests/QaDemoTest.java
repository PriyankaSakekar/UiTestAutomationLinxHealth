package com.example.tests;
import com.demosite.framework.config.ConfigReader;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.demosite.framework.utils.ExtentReportManager;
import com.demosite.framework.utils.ScreenshotUtils;
import org.testng.annotations.*;
import com.demosite.framework.core.DriverFactory;
import com.demosite.framework.pages.StudentRegistrationFormPage;
import com.demosite.framework.utils.BasePage;
import com.demosite.framework.utils.JsonDataReader;
import org.openqa.selenium.Keys;
import org.testng.Assert;

import java.io.File;
import java.lang.reflect.Method;
import org.testng.annotations.AfterMethod;


import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Map;

public class QaDemoTest extends BasePage
{
    ExtentReports extent;
    ExtentTest test;
    StudentRegistrationFormPage am;

    @BeforeClass
    public void initializeReport() {

        extent = ExtentReportManager.getReport();
    }

    @BeforeMethod
    public void practiceFormOpeningBeforeEachTest(Method method) {
        extent = ExtentReportManager.getReport();
        test = extent.createTest(method.getName());
        DriverFactory.getDriver().get(ConfigReader.get("demoqa.url"));
        am = new StudentRegistrationFormPage();
    }

    @DataProvider(name = "tc1_PositiveFlowData")
    public Object[][] getPositiveFlowData() throws IOException {
        return JsonDataReader.readJsonData(
                "src/test/resources/TestData/TC1_TestDataPositiveCase.json"
        );
    }

    @Test(dataProvider = "tc1_PositiveFlowData")
    public void verifyTc1PositiveFlow(Map<String, String> data) throws InterruptedException {
        test.info("Starting Positive Test Case");
        am.enterFirstName(data.get("firstName"));
        test.info("First Name is entered");
        am.enterLastName(data.get("lastName"));
        test.info("Last Name is entered");
        am.enterEmailInput(data.get("email"));
        test.info("Email Address is entered");
        am.selectGender(data.get("gender"));
        test.info("Gender is selected");
        am.enterMobileInput(data.get("mobile"));
        test.info("Mobile Number is entered");
        am.enterDateOfBirth(data.get("dob"));
        test.info("Date of Birth selected: " + data.get("dob"));
        am.enterSubjectInput(data.get("subject"));
        am.getSubjectInput().sendKeys(Keys.ENTER);
        test.info("Subject is entered");
        am.selectSportsHobby();
        test.info("Hobby is selected");
        am.uploadPicture(data.get("picture"));
        test.info("Picture uploaded successfully");
        am.enterCurrentAddress(data.get("address"));
        test.info("Address is entered");
        am.selectStateDropdown();
        am.selectState(data.get("state"));
        test.info("State is selected");
        am.selectCityDropdown();
        am.selectCity(data.get("city"));
        test.info("City is selected");
        am.clickSubmitButton();
        test.info("Clicked on Submit Button");

        //Started Assertion
        Assert.assertEquals(am.getSuccessModalTitle(), "Thanks for submitting the form", "Success modal title mismatch");
        test.info("Verified Title of the New Window after Submit button is clicked");

        Assert.assertTrue(am.getSubmittedValue("Student Name").contains(data.get("firstName")));
        test.info("Assertion on FirstName");

        Assert.assertTrue(am.getSubmittedValue("Student Name").contains(data.get("lastName")));
        test.info("Assertion on SecondName");

        Assert.assertEquals(am.getSubmittedValue("Student Email"),data.get("email"));
        test.info("Assertion on EmailAddress");

        Assert.assertEquals(am.getSubmittedValue("Mobile"),data.get("mobile"));
        test.info("Assertion on MobileNumber");

        Assert.assertEquals(am.getSubmittedValue("Gender"),data.get("gender"));
        test.info("Assertion on Gender");

        Assert.assertEquals(am.getSubmittedValue("Subjects"),data.get("subject"));
        test.info("Assertion on Subject");

        Assert.assertEquals(am.getSubmittedValue("Hobbies"),data.get("hobby"));
        test.info("Assertion on Hobby");

        Assert.assertEquals(am.getSubmittedValue("Address"),data.get("address"));
        test.info("Assertion on Address");

        String expectedDob = LocalDate.parse(data.get("dob"),DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH)).format(DateTimeFormatter.ofPattern("dd MMMM,yyyy", Locale.ENGLISH));
        Assert.assertEquals(am.getSubmittedValue("Date of Birth"), expectedDob, "Date of Birth mismatch");
        test.info("Date of Birth validated successfully");

        Assert.assertEquals(am.getSubmittedValue("Picture"),new File(data.get("picture")).getName(), "Uploaded picture name mismatch");
        test.info("Uploaded picture validated successfully");

        test.info("End of Positive Test Case");

    }
    @DataProvider(name = "tc2_NegativeFlowData")
    public Object[][] getNegativeFlowData() throws IOException {
        return JsonDataReader.readJsonData(
                "src/test/resources/TestData/TC2_TestDataNegativeCase.json"
        );
    }

    @Test(dataProvider = "tc2_NegativeFlowData")
    public void verifyTc2NegativeFlow(Map<String, String> data) {
        test.info("Starting Negative Test Case");
        am.enterFirstName(data.get("firstName"));
        test.info("First Name is entered");
        am.enterLastName(data.get("lastName"));
        test.info("Last Name is entered");
        am.enterEmailInput(data.get("email"));
        test.info("Email Address is entered");
        test.info("Gender is NOT selected");
        am.enterMobileInput(data.get("mobile"));
        test.info("Mobile Number is entered");
        am.enterDateOfBirth(data.get("dob"));
        test.info("Date of Birth selected: " + data.get("dob"));;
        am.enterSubjectInput(data.get("subject"));
        am.getSubjectInput().sendKeys(Keys.ENTER);
        test.info("Subject is entered");
        am.selectSportsHobby();
        test.info("Hobby is selected");
        am.uploadPicture(data.get("picture"));
        test.info("Picture uploaded successfully");
        am.enterCurrentAddress(data.get("address"));
        test.info("Address is entered");
        am.selectStateDropdown();
        am.selectState(data.get("state"));
        test.info("State is selected");
        am.selectCityDropdown();
        am.selectCity(data.get("city"));
        test.info("City is selected");
        am.clickSubmitButton();
        test.info("Clicked on Submit Button");

        //Started Assertion
        Assert.assertTrue(am.isMaleGenderHighlightedRed(),"Male Gender field is not highlighted in red");
        test.info("Assertion on Male Gender is highlighted in Red color");

        Assert.assertTrue(am.isFemaleGenderHighlightedRed(),"Female Gender field is not highlighted in red");
        test.info("Assertion on Female Gender is highlighted in Red color");

        Assert.assertTrue(am.isOtherGenderHighlightedRed(),"Other Gender field is not highlighted in red");
        test.info("Assertion on Other Gender is highlighted in Red color");

        Assert.assertFalse(am.isSuccessModalDisplayed(),"Form submitted successfully without selecting Gender");
        test.info("Assertion on Form is not display after click on submit button");
        test.info("End of Negative Test Case");

    }
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (test == null) {
                return;
            }
            if (result.getStatus() == ITestResult.FAILURE) {
                test.fail(result.getThrowable());
                if (DriverFactory.getDriver() != null) {
                    String screenshotPath = ScreenshotUtils.captureScreenshot(DriverFactory.getDriver(), result.getName());
                    System.out.println("Screenshot saved: " + screenshotPath);
                    String screenshot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BASE64);
                    test.addScreenCaptureFromBase64String(screenshot, "Failure Screenshot");
                }
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                test.pass("Test Case Passed Successfully");
            } else if (result.getStatus() == ITestResult.SKIP) {
                test.skip("Test Case Skipped");
            }
        } catch (Exception e) {
            System.out.println("Reporting failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @AfterClass(alwaysRun = true)
    public void generateReport() {
        try {
            if (extent != null) {
                extent.flush();
            }
            System.out.println("HTML report generated successfully");
        } finally {
            if (DriverFactory.getDriver() != null) {
                DriverFactory.quitDriver();
            }
        }
    }
}
