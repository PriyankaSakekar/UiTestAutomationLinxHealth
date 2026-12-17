package com.demosite.framework.pages;

import com.demosite.framework.core.DriverFactory;
import com.demosite.framework.utils.Waits;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class StudentRegistrationFormPage {
    private final WebDriver driver;
    private final Waits waits;
    private final WebDriverWait wait;
    private static final Logger logger = LogManager.getLogger(StudentRegistrationFormPage.class);

    public StudentRegistrationFormPage() {
        this.driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
        this.waits = new Waits(driver, 15);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    @FindBy(id = "firstName")
    private WebElement firstNameInput;
    public void enterFirstName(String name)
    {
        logger.info("Entering first name");
        firstNameInput.sendKeys(name);
    }


    @FindBy(id = "lastName")
    private WebElement lastNameInput;
    public void enterLastName(String name)
    {
        logger.info("Entering last name");
        lastNameInput.sendKeys(name);
    }

    @FindBy(id = "userEmail")
    private WebElement emailInput;
    public void enterEmailInput(String emailid)
    {
        logger.info("Entering Email Address");
        emailInput.sendKeys(emailid);
    }



    @FindBy(id = "userNumber")
    private WebElement mobileInput;
    public void enterMobileInput(String mobilenumber)
    {
        logger.info("Entering phone Number");
        mobileInput.sendKeys(mobilenumber);
    }

    @FindBy(id = "subjectsInput")
    private WebElement subjectInput;
    public void enterSubjectInput(String subject)
    {
        logger.info("Entering Subject");
        subjectInput.sendKeys(subject);
    }

    public WebElement getSubjectInput()
    {
        return subjectInput;
    }

    // Hobbies - Sports
    @FindBy(id = "hobbies-checkbox-1")
    private WebElement hobbiesSportsInput;
    public void selectSportsHobby() {
        logger.info("Selecting Sports hobby");
        hobbiesSportsInput.click();
    }

    // Hobbies - Reading
    @FindBy(id = "hobbies-checkbox-2")
    private WebElement hobbiesReadingInput;
    public void selectReadingHobby() {
        logger.info("Selecting Reading hobby");
        hobbiesReadingInput.click();
    }

    // Hobbies - Music
    @FindBy(id = "hobbies-checkbox-3")
    private WebElement hobbiesMusicInput;
    public void selectMusicHobby() {
        logger.info("Selecting Music hobby");
        hobbiesMusicInput.click();
    }

    // Current Address
    @FindBy(id = "currentAddress")
    private WebElement currentAddressInput;
    public void enterCurrentAddress(String address) {
        logger.info("Entering Address");
        currentAddressInput.sendKeys(address);
    }

    // Select State Dropdown
    @FindBy(id = "react-select-3-input")
    private WebElement clickOnSelectStateInput;
    public void selectStateDropdown() {
        logger.info("Selecting state");
        clickOnSelectStateInput.click();
    }

    // Select State - NCR
    public void selectState(String state) {
        WebElement stateOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[text()='" + state + "']")
                )
        );
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                stateOption
        );
        try {
            stateOption.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", stateOption);
        }
    }

    // Select City Dropdown
    @FindBy(id = "react-select-4-input")
    private WebElement clickOnSelectCityInput;
    public void selectCityDropdown() {
        logger.info("Selecting City");
        clickOnSelectCityInput.click();
    }

    public void selectCity(String city) {
        WebElement cityOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[text()='" + city + "']")
                )
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                cityOption
        );

        try {
            cityOption.click();
        } catch (ElementClickInterceptedException e) {
            js.executeScript("arguments[0].click();", cityOption);
        }
    }


    public void selectGender(String gender) {
        logger.info("Selecting gender");
        if (gender == null || gender.isBlank()) {
            return;
        }

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[text()='" + gender + "']")
        )).click();
    }

    // Submit Button
    @FindBy(xpath = "//button[@id='submit']")
    private WebElement clickOnSubmitButton;

    public void clickSubmitButton() {
        logger.info("Clicking on Submit Button");
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                clickOnSubmitButton
        );
        js.executeScript(
                "arguments[0].click();",
                clickOnSubmitButton
        );
    }



    @FindBy(id = "example-modal-sizes-title-lg")
    private WebElement successModalTitle;
    public String getSuccessModalTitle() {
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOf(
                successModalTitle)).getText();
    }


    public String getSubmittedValue(String fieldName) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//td[text()='" + fieldName
                                + "']/following-sibling::td[1]")
                )
        );
        return element.getText();
    }


    @FindBy(xpath = "//label[@for='gender-radio-1']")
    private WebElement maleGenderLabel;
    public boolean isMaleGenderHighlightedRed() {
        String actualColor = maleGenderLabel.getCssValue("color");
        String hexColor = Color.fromString(actualColor).asHex();
        System.out.println("Male Gender validation color: " + hexColor);
        return hexColor.equalsIgnoreCase("#dc3545");
    }
    @FindBy(xpath = "//label[@for='gender-radio-2']")
    private WebElement femaleGenderLabel;
    public boolean isFemaleGenderHighlightedRed() {
        String actualColor = femaleGenderLabel.getCssValue("color");
        String hexColor = Color.fromString(actualColor).asHex();
        System.out.println("Female Gender validation color: " + hexColor);
        return hexColor.equalsIgnoreCase("#dc3545");
    }

    @FindBy(xpath = "//label[@for='gender-radio-3']")
    private WebElement otherGenderLabel;
    public boolean isOtherGenderHighlightedRed() {
        String actualColor = otherGenderLabel.getCssValue("color");
        String hexColor = Color.fromString(actualColor).asHex();
        System.out.println("Other Gender validation color: " + hexColor);
        return hexColor.equalsIgnoreCase("#dc3545");
    }

    public boolean isSuccessModalDisplayed() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("example-modal-sizes-title-lg")
                    )
            ).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }


    @FindBy(xpath = "//input[@id='uploadPicture']")
    private WebElement uploadPictureInput;

    public void uploadPicture(String filePath) {
        String absolutePath = new File(filePath).getAbsolutePath();
        uploadPictureInput.sendKeys(absolutePath);
    }

    // Date of Birth Input
    @FindBy(xpath = "//input[@id='dateOfBirthInput']")
    private WebElement dateOfBirthInput;

    // Year Dropdown
    @FindBy(xpath = "//select[@class='react-datepicker__year-select']")
    private WebElement yearDropdown;

    // Month Dropdown
    @FindBy(xpath = "//select[@class='react-datepicker__month-select']")
    private WebElement monthDropdown;

    public void enterDateOfBirth(String dob) {

        // Convert JSON date into LocalDate
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);

        LocalDate date = LocalDate.parse(dob, formatter);

        // Open date picker
        dateOfBirthInput.click();

        // Select Year
        Select year = new Select(yearDropdown);
        year.selectByVisibleText(String.valueOf(date.getYear()));

        // Select Month
        Select month = new Select(monthDropdown);
        month.selectByValue(String.valueOf(date.getMonthValue() - 1));

        // Select Day dynamically
        String dayXpath =
                "//div[contains(@class,'react-datepicker__day--"
                        + String.format("%03d", date.getDayOfMonth())
                        + "') and not(contains(@class,'outside-month'))]";

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(dayXpath))).click();
    }
}
