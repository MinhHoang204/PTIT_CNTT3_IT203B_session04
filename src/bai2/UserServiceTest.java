package bai2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class UserServiceTest {
    private final UserService userService = new UserService();

    @Test
    void shouldReturnTrueWhenAgeIs18OrAbove() {
        int age = 18;
        boolean result = userService.checkRegistrationAge(age);
        assertTrue(result);
    }

    @Test
    void shouldReturnFalseWhenAgeIsBelow18() {
        int age = 17;
        boolean result = userService.checkRegistrationAge(age);
        assertFalse(result);
    }

    @Test
    void shouldThrowExceptionWhenAgeIsNegative() {
        int age = -5;

        assertThrows(IllegalArgumentException.class, () -> {
            userService.checkRegistrationAge(age);
        });
    }
}
