import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Find and count every digit (0-9)
        Pattern pattern = Pattern.compile("[0-9]"); // or "\\d"
        Matcher matcher = pattern.matcher(str);
        int digitCount = 0;
        while (matcher.find()) {
            digitCount++;
        }
        System.out.println("Digit count: " + digitCount);

        sc.close();
    }
}
