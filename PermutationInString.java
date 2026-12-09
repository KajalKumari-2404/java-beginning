import java.util.Arrays;

public class PermutationInString {
    public static void main(String[] args) {

        String s1 = "ab";
        String s2 = "eidbaooo";

        boolean found = false;

        for (int i = 0; i <= s2.length() - s1.length(); i++) {

            String sub = s2.substring(i, i + s1.length());

            char[] a = s1.toCharArray();
            char[] b = sub.toCharArray();

            Arrays.sort(a);
            Arrays.sort(b);

            if (Arrays.equals(a, b)) {
                found = true;
                break;
            }
        }

        System.out.println(found);
    }
}
