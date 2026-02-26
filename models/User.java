package models;

public abstract class User {

    private int userId;
    private String username;
    private String password;

    public User(int userId, String username, String password) {
        if (userId <= 0)
            throw new IllegalStateException("User ID cannot be negative.");
        if (username == null || username.isBlank())
            throw new IllegalArgumentException("Username cannot be empty.");
        if (password == null || password.isBlank())
            throw new IllegalArgumentException("Password cannot be empty.");
        this.userId = userId;
        this.username = username.trim();
        this.password = password.trim();

    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getUserId() {
        return userId;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " [" + userId + "] " + username;
    }

}
