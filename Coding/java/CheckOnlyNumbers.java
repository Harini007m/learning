import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CheckOnlyNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Matches one or more digits (0-9); returns false for empty string
        Pattern pattern = Pattern.compile("[0-9]+"); // or "\\d+"
        Matcher matcher = pattern.matcher(str);
        boolean isOnlyNumbers = matcher.matches();
        System.out.println("Only numbers: " + isOnlyNumbers);

        sc.close();
    }
}
