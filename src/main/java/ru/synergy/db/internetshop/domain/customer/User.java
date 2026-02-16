package ru.synergy.db.internetshop.domain.customer;

public class User {
    private final String id;
    private final String fullName;
    private final String email;

    public User(String id, String fullName, String email) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("User id must not be empty");
        }
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("User name must not be empty");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("User email must be valid");
        }
        this.id = id;
        this.fullName = fullName;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }
}
