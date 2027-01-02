public class RansomNote {
    public static void main(String[] args) {
        String s = "aa", m = "aab";

        for (char c : s.toCharArray()) {
            int i = m.indexOf(c);
            if (i == -1) {
                System.out.println(false);
                return;
            }
            m = m.substring(0, i) + m.substring(i + 1);
        }
        System.out.println(true);
    }
}
