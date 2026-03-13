package btth;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestUserService {
    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService();
    }

    @Test
    void shouldAddUserSuccessfullyWhenUsernameIsValid() {
        User user = new User(1, "john", "john@gmail.com");
        userService.addUser(user);
        assertEquals(1, userService.getUsers().size());
    }

    @Test
    void shouldThrowExceptionWhenUsernameIsNull() {
        User user = new User(1, null, "test@gmail.com");
        assertThrows(IllegalArgumentException.class, () -> {
            userService.addUser(user);
        });
    }

    @Test
    void shouldReturnNullWhenUserIdDoesNotExist() {
        userService.addUser(new User(1, "john", "john@gmail.com"));
        User result = userService.findUserById(999);
        assertNull(result);
    }

    @Test
    void shouldReturnTrueWhenEmailFormatIsValid() {
        String email = "example@gmail.com";
        boolean result = userService.isValidEmail(email);
        assertTrue(result);
    }
}