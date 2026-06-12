package chatapplication;

public class User {
    // These are the pieces of information we need to store for every user
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String phoneNumber;

    // This is the "Constructor" - it builds a new User object with data
    public User(String username, String password, String firstName, String lastName, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
    }

    // These "Getters" allow other classes to read the user's data
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhoneNumber() { return phoneNumber; }
}