import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class DemoQaParameterizedTest {

    @BeforeEach
    void setUp() {

        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";

        open("https://demoqa.com/text-box");

        executeJavaScript("""
                document.getElementById('fixedban')?.remove();
                document.querySelector('footer')?.remove();
                """);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "Иван Иванов",
            "Петр Петров",
            "John Smith"
    })
    void textBoxNameTest(String fullName) {

        $("#userName").setValue(fullName);
        $("#userEmail").setValue("test@test.com");
        $("#currentAddress").setValue("Almaty");
        $("#permanentAddress").setValue("Kazakhstan");

        $("#submit").scrollTo().click();

        $("#name").shouldHave(text(fullName));
    }

    @ParameterizedTest
    @CsvSource({
            "'Иван Иванов', ivan@test.com",
            "'Петр Петров', petr@test.com",
            "'John Smith', john@test.com"
    })
    void textBoxEmailTest(String fullName, String email) {

        $("#userName").setValue(fullName);
        $("#userEmail").setValue(email);
        $("#currentAddress").setValue("Address");
        $("#permanentAddress").setValue("Address");

        $("#submit").scrollTo().click();

        $("#email").shouldHave(text(email));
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

        $("#userName").setValue(name);
        $("#userEmail").setValue("test@test.com");
        $("#currentAddress").setValue(address);
        $("#permanentAddress").setValue(address);

        $("#submit").scrollTo().click();

        $("#output").shouldHave(text(address));
    }
}
