public class FirstOccuranceOfString {
    public static void main(String[] args) {
        FirstOccuranceOfString obj = new FirstOccuranceOfString();
        String haystack = "sadbutsad";
        String needle = "sad";

        int index = obj.strStr(haystack, needle);
        System.out.println("First occurrence index: " + index);
    }

    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        if (m > n) {
            return -1;
        }
        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }
            if (j == m) {
                return i;
            }
        }
        return -1;
    }
}
