package chatapplication;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class RegistrationTest {

    @Test
    public void testCheckUserNameValid() {
        // Test that a username with an underscore and length <= 5 is valid
        assertTrue(Registration.checkUserName("kh_")); 
    }

    @Test
    public void testCheckUserNameInvalid() {
        // Test that a long username without an underscore is invalid
        assertFalse(Registration.checkUserName("khanyi")); 
    }
    public static void main(String[] args) {
        RegistrationTest test = new RegistrationTest();
        try {
            test.testCheckUserNameValid();
            test.testCheckUserNameInvalid();
            System.out.println("Tests passed successfully!");
        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}