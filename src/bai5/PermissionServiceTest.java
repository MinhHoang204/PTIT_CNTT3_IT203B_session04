package bai5;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

public class PermissionServiceTest {
    private PermissionService service = new PermissionService();
    private User testUser;

    @AfterEach
    void tearDown() {
        testUser = null; // dọn dẹp object giả
    }

    @Test
    void adminShouldBeAbleToDeleteUser() {
        testUser = new User("admin1", Role.ADMIN);
        boolean result = service.canPerformAction(testUser, Action.DELETE_USER);
        assertTrue(result);
    }

    @Test
    void adminShouldBeAbleToLockUser() {
        testUser = new User("admin1", Role.ADMIN);
        boolean result = service.canPerformAction(testUser, Action.LOCK_USER);
        assertTrue(result);
    }

    @Test
    void moderatorShouldBeAbleToLockUser() {
        testUser = new User("mod1", Role.MODERATOR);
        boolean result = service.canPerformAction(testUser, Action.LOCK_USER);
        assertTrue(result);
    }

    @Test
    void moderatorShouldNotBeAbleToDeleteUser() {
        testUser = new User("mod1", Role.MODERATOR);
        boolean result = service.canPerformAction(testUser, Action.DELETE_USER);
        assertFalse(result);
    }

    @Test
    void userShouldBeAbleToViewProfile() {
        testUser = new User("user1", Role.USER);
        boolean result = service.canPerformAction(testUser, Action.VIEW_PROFILE);
        assertTrue(result);
    }

    @Test
    void userShouldNotBeAbleToDeleteUser() {
        testUser = new User("user1", Role.USER);
        boolean result = service.canPerformAction(testUser, Action.DELETE_USER);
        assertFalse(result);
    }
}
