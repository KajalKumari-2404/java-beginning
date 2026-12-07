public class ValidAnagram {
    public static void main(String[] args) {

        String s = "anagram";
        String t = "nagaram";

        int[] count = new int[26];

        if (s.length() != t.length()) {
            System.out.println(false);
            return;
        }

        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                System.out.println(false);
                return;
            }
        }

        System.out.println(true);
    }
}