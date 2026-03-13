package bai5;

public class PermissionService {
    public boolean canPerformAction(User user, Action action) {
        if (user == null || action == null) {
            return false;
        }

        switch (user.getRole()) {
            case ADMIN:
                return true;

            case MODERATOR:
                return action == Action.LOCK_USER;

            case USER:
                return action == Action.VIEW_PROFILE;

            default:
                return false;
        }
    }
}