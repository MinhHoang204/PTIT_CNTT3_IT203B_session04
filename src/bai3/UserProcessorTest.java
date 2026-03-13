package bai3;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserProcessorTest {
    private UserProcessor userProcessor;

    @BeforeEach
    void setUp() {
        userProcessor = new UserProcessor();
    }

    @Test
    void shouldConvertEmailToLowercaseWhenEmailIsValid() {
        String inputEmail = "Example@Gmail.com";
        String result = userProcessor.processEmail(inputEmail);
        assertEquals("example@gmail.com", result);
    }

    @Test
    void shouldThrowExceptionWhenEmailDoesNotContainAtSymbol() {
        String inputEmail = "examplegmail.com";

        assertThrows(IllegalArgumentException.class, () -> {
            userProcessor.processEmail(inputEmail);
        });
    }

    @Test
    void shouldThrowExceptionWhenEmailDoesNotContainDomain() {
        String inputEmail = "example@";

        assertThrows(IllegalArgumentException.class, () -> {
            userProcessor.processEmail(inputEmail);
        });
    }
}
