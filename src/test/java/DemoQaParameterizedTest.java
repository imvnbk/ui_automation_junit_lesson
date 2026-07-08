import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DemoQaParameterizedTest {

    private WebDriver driver;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "Иван Иванов",
            "Петр Петров",
            "John Smith"
    })
    void textBoxNameTest(String fullName) {

        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName")).sendKeys(fullName);
        driver.findElement(By.id("userEmail")).sendKeys("test@test.com");
        driver.findElement(By.id("currentAddress")).sendKeys("Almaty");
        driver.findElement(By.id("permanentAddress")).sendKeys("Kazakhstan");

        WebElement submit = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
        submit.click();

        String actualName = driver.findElement(By.id("name")).getText();

        assertTrue(actualName.contains(fullName));
    }

    @ParameterizedTest
    @CsvSource({
            "'Иван Иванов', ivan@test.com",
            "'Петр Петров', petr@test.com",
            "'John Smith', john@test.com"
    })
    void textBoxEmailTest(String fullName, String email) {

        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName")).sendKeys(fullName);
        driver.findElement(By.id("userEmail")).sendKeys(email);
        driver.findElement(By.id("currentAddress")).sendKeys("Address");
        driver.findElement(By.id("permanentAddress")).sendKeys("Address");

        WebElement submit = driver.findElement(By.id("submit"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
        submit.click();

        String actualEmail = driver.findElement(By.id("email")).getText();

        assertTrue(actualEmail.contains(email));
    }

    static Stream<Arguments> addressProvider() {
        return Stream.of(
                Arguments.of("Иван", "Алматы"),
                Arguments.of("Петр", "Астана"),
                Arguments.of("John", "London")
        );
    }

    @ParameterizedTest
    @MethodSource("addressProvider")
    void textBoxAddressTest(String name, String address) {

        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName")).sendKeys(name);
        driver.findElement(By.id("userEmail")).sendKeys("test@test.com");
        driver.findElement(By.id("currentAddress")).sendKeys(address);
        driver.findElement(By.id("permanentAddress")).sendKeys(address);

        WebElement submit = driver.findElement(By.id("submit"));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", submit);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement output = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("output"))
        );

        assertTrue(output.getText().contains(address));
    }
}