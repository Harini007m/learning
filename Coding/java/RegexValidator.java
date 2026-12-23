import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexValidator {

    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final Pattern MOBILE_PATTERN =
        Pattern.compile("^[6-9]\\d{9}$");

    private static final Pattern USERNAME_PATTERN =
        Pattern.compile("^[a-zA-Z]\\w{4,14}$");

    private static final Pattern PASSWORD_PATTERN =
        Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$");

    public static boolean isValid(Pattern pattern, String input) {
        if (input == null) {
            return false;
        }
        Matcher matcher = pattern.matcher(input);
        return matcher.matches();
    }

    public static boolean isValidEmail(String email) {
        return isValid(EMAIL_PATTERN, email);
    }

    public static boolean isValidMobile(String mobile) {
        return isValid(MOBILE_PATTERN, mobile);
    }

    public static boolean isValidUsername(String username) {
        return isValid(USERNAME_PATTERN, username);
    }

    public static boolean isValidPassword(String password) {
        return isValid(PASSWORD_PATTERN, password);
    }

    public static void main(String[] args) {
        System.out.println("Email valid: " + isValidEmail("user@example.com"));
        System.out.println("Mobile valid: " + isValidMobile("9876543210"));
        System.out.println("Username valid: " + isValidUsername("dev_user1"));
        System.out.println("Password valid: " + isValidPassword("Strong@123"));
    }
}
