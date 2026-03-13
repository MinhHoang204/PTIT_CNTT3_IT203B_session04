package bai4;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordServiceTest {
    PasswordService service = new PasswordService();

    @Test
    void shouldReturnStrongWhenPasswordMeetsAllRequirements() {
        String password = "Abc123!@";
        String result = service.evaluatePasswordStrength(password);
        assertEquals("Strong", result);
    }

    @Test
    void shouldReturnWeakForInvalidPasswordCases() {
        String noUppercase = "abc123!@";
        String noSpecialChar = "Abc12345";
        String tooShort = "Ab1!";

        String result1 = service.evaluatePasswordStrength(noUppercase);
        String result2 = service.evaluatePasswordStrength(noSpecialChar);
        String result3 = service.evaluatePasswordStrength(tooShort);

        assertAll(
                () -> assertEquals("Weak", result1),
                () -> assertEquals("Weak", result2),
                () -> assertEquals("Weak", result3)
        );
    }
}
