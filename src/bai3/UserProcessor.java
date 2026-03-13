package bai3;

public class UserProcessor {
    public String processEmail(String email) {

        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email format");
        }

        String[] parts = email.split("@");

        if (parts.length != 2 || !parts[1].contains(".")) {
            throw new IllegalArgumentException("Invalid email domain");
        }

        return email.toLowerCase();
    }
}