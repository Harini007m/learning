import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ValidateMobileNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a 10-digit mobile number: ");
        String mobile = sc.nextLine();

        // Standard Indian 10-digit mobile format (starts with 6, 7, 8, or 9)
        Pattern pattern = Pattern.compile("[6-9][0-9]{9}");
        Matcher matcher = pattern.matcher(mobile);
        boolean isValidMobile = matcher.matches();
        System.out.println("Valid mobile: " + isValidMobile);

        sc.close();
    }
}
