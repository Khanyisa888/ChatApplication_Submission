package chatapplication;

public class Login {

    // This method returns true if the login is successful
    public boolean returnLoginStatus(boolean isLoginSuccessful) {
        return isLoginSuccessful;
    }

    // This method performs the actual check against the registered user
    public boolean loginUser(String username, String password, User user) {
        if (username.equals(user.getUsername()) && password.equals(user.getPassword())) {
            return true;
        } else {
            return false;
        }
    }
    
    // Method to return a message based on login status
    public String returnLoginMessage(boolean isLoginSuccessful) {
        if (isLoginSuccessful) {
            return "Welcome, it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}