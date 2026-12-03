public class LongestSubstring {
    public static void main(String[] args) {

        String s = "abcabcbb";

        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {
            String sub = "";

            for (int j = i; j < s.length(); j++) {

                if (sub.contains("" + s.charAt(j))) {
                    break;
                }

                sub += s.charAt(j);
                maxLength = Math.max(maxLength, sub.length());
            }
        }

        System.out.println(maxLength);
    }
}