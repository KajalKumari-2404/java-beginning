import java.util.*;

public class PalindromePartitioning {

    static List<List<String>> result = new ArrayList<>();

    public static void partition(String s, int start, List<String> path) {

        if (start == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int end = start; end < s.length(); end++) {

            String sub = s.substring(start, end + 1);

            if (isPalindrome(sub)) {
                path.add(sub);
                partition(s, end + 1, path);
                path.remove(path.size() - 1);
            }
        }
    }

    static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {

        String s = "aab";

        partition(s, 0, new ArrayList<>());

        System.out.println(result);
    }
}
