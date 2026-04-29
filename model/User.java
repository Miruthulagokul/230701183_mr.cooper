package model;

public abstract class User {
    protected String username;
    protected int userID;
    protected String email;
    protected String password;

    public User(String username, int userID, String email, String password) {
        this.username = username;
        this.userID = userID;
        this.email = email;
        this.password = password;
    }

    public boolean login(String email, String password) {
        if (this.email.equals(email) && this.password.equals(password)) {
            System.out.println("Login Successful!");
            return true;
        }
        System.out.println("Invalid Credentials!");
        return false;
    }

    public abstract void displayUserType();

    public String getUsername() { return username; }
    public int getUserID() { return userID; }
    public String getEmail() { return email; }

    public void updateProfile(String username, String email) {
        this.username = username;
        this.email = email;
        System.out.println("Profile Updated!");
    }
}