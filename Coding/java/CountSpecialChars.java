import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CountSpecialChars {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Match everything except letters, numbers, and spaces (remove \\s to count spaces too)
        Pattern pattern = Pattern.compile("[^a-zA-Z0-9\\s]");
        Matcher matcher = pattern.matcher(str);
        int specialCount = 0;
        while (matcher.find()) {
            specialCount++;
        }
        System.out.println("Special character count: " + specialCount);

        sc.close();
    }
}
