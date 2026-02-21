import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FindworkRegisterFunctionalityTest {
    private final WebDriver driver = new ChromeDriver();
    private WebElement firstNameInput;
    private WebElement lastNameInput;
    private WebElement emailInput;
    private WebElement passwordInput;
    private WebElement birthDateInput;
    private WebElement submitButton;

    @BeforeEach
    void setup() {
        // Navigate to register page
        driver.get("http://localhost:8080/register/person");
        driver.manage().window().maximize();

        // Get inputs
        firstNameInput = driver.findElement(By.id("firstName"));
        lastNameInput = driver.findElement(By.id("lastName"));
        emailInput = driver.findElement(By.id("email"));
        passwordInput = driver.findElement(By.id("password"));
        birthDateInput = driver.findElement(By.id("birthDate"));
        submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
    }

    @AfterEach
    void cleanup() {
        driver.quit();
    }

    @Test
    @DisplayName("Given new user, when all data is valid, then redirect to account edit page")
    void givenNewUser_whenAllDataIsValid_thenRedirectToAccountEditPage() {
        // Fill in the form
        firstNameInput.sendKeys("Ivan");
        lastNameInput.sendKeys("Ivanov");
        emailInput.sendKeys(generateEmail(true));
        passwordInput.sendKeys("12345678");
        birthDateInput.sendKeys("01/01/2000");
        submitButton.click();

        // Assert that we are redirected to the account edit page
        assertTrue(driver.getCurrentUrl().endsWith("/edit"));
    }

    @Test
    @DisplayName("Given new user, when first name is not entered, then registration does not happen")
    void givenNewUser_whenFirstNameIsEmpty_thenNoRedirect() {
        // Fill in the form
        lastNameInput.sendKeys("Ivanov");
        emailInput.sendKeys(generateEmail(true));
        passwordInput.sendKeys("12345678");
        birthDateInput.sendKeys("01/01/2000");

        // Submit the form
        submitButton.click();

        // Assert that we are not redirected
        assertEquals("http://localhost:8080/register/person", driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Given new user, when last name is not entered, then registration does not happen")
    void givenNewUser_whenLastNameIsEmpty_thenNoRedirect() {
        // Fill in the form
        firstNameInput.sendKeys("Ivan");
        emailInput.sendKeys(generateEmail(true));
        passwordInput.sendKeys("12345678");
        birthDateInput.sendKeys("01/01/2000");

        // Submit the form
        submitButton.click();

        // Assert that we are not redirected
        assertEquals("http://localhost:8080/register/person", driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Given new user, when email is not entered, then registration does not happen")
    void givenNewUser_whenEmailIsEmpty_thenNoRedirect() {
        // Fill in the form
        firstNameInput.sendKeys("Ivan");
        lastNameInput.sendKeys("Ivanov");
        passwordInput.sendKeys("12345678");
        birthDateInput.sendKeys("01/01/2000");

        // Submit the form
        submitButton.click();

        // Assert that we are not redirected
        assertEquals("http://localhost:8080/register/person", driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Given new user, when password is not entered, then registration does not happen")
    void givenNewUser_whenPasswordIsEmpty_thenNoRedirect() {
        // Fill in the form
        firstNameInput.sendKeys("Ivan");
        lastNameInput.sendKeys("Ivanov");
        emailInput.sendKeys(generateEmail(true));
        birthDateInput.sendKeys("01/01/2000");

        // Submit the form
        submitButton.click();

        // Assert that we are not redirected
        assertEquals("http://localhost:8080/register/person", driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Given new user, when birth date is not entered, then registration does not happen")
    void givenNewUser_whenBirthDateIsEmpty_thenNoRedirect() {
        // Fill in the form
        firstNameInput.sendKeys("Ivan");
        lastNameInput.sendKeys("Ivanov");
        emailInput.sendKeys(generateEmail(true));
        passwordInput.sendKeys("12345678");

        // Submit the form
        submitButton.click();

        // Assert that we are not redirected
        assertEquals("http://localhost:8080/register/person", driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Given new user, when email is not valid, then registration does not happen")
    void givenNewUser_whenEmailIsNotValid_thenNoRedirect() {
        // Fill in the form
        firstNameInput.sendKeys("Ivan");
        lastNameInput.sendKeys("Ivanov");
        emailInput.sendKeys(generateEmail(false));
        passwordInput.sendKeys("12345678");
        birthDateInput.sendKeys("01/01/2000");

        // Submit the form
        submitButton.click();

        // Assert that we are not redirected
        assertEquals("http://localhost:8080/register/person", driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Given new user, when age is under 16, then registration does not happen")
    void givenNewUser_whenAgeIsUnder16_thenNoRedirect() {
        // Fill in the form
        firstNameInput.sendKeys("Ivan");
        lastNameInput.sendKeys("Ivanov");
        emailInput.sendKeys(generateEmail(true));
        passwordInput.sendKeys("12345678");
        birthDateInput.sendKeys("01/01/2010");

        // Submit the form
        submitButton.click();

        // Assert that we are not redirected
        assertEquals("http://localhost:8080/register/person", driver.getCurrentUrl());
    }

    @Test
    @DisplayName("Given new user, when password is shorter than 8 chars, then registration does not happen")
    void givenNewUser_whenPasswordIsShorterThanEightChars_thenNoRedirect() {
        // Fill in the form
        firstNameInput.sendKeys("Ivan");
        lastNameInput.sendKeys("Ivanov");
        emailInput.sendKeys(generateEmail(true));
        passwordInput.sendKeys("1234");
        birthDateInput.sendKeys("01/01/2000");

        // Submit the form
        submitButton.click();

        // Assert that we are not redirected
        assertEquals("http://localhost:8080/register/person", driver.getCurrentUrl());
    }

    private String generateEmail(boolean valid) {
        var generated = UUID.randomUUID();

        return valid ? generated + "@gmail.com" : generated.toString();
    }
}
