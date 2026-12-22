import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CheckOnlyAlphabets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Matches one or more English letters (no spaces or numbers)
        Pattern pattern = Pattern.compile("[a-zA-Z]+");
        Matcher matcher = pattern.matcher(str);
        boolean isOnlyAlphabets = matcher.matches();
        System.out.println("Only alphabets: " + isOnlyAlphabets);

        sc.close();
    }
}
