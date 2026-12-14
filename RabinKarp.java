
public class RabinKarp {
    public static void main(String[] args) {

        String text = "ababcabc";
        String pattern = "abc";

        int n = text.length();
        int m = pattern.length();

        int base = 256;
        int mod = 101;

        int pHash = 0, tHash = 0;
        int h = 1;

        for (int i = 0; i < m - 1; i++)
            h = (h * base) % mod;

        for (int i = 0; i < m; i++) {
            pHash = (base * pHash + pattern.charAt(i)) % mod;
            tHash = (base * tHash + text.charAt(i)) % mod;
        }

        for (int i = 0; i <= n - m; i++) {

            if (pHash == tHash &&
                text.substring(i, i + m).equals(pattern)) {
                System.out.println("Found at index: " + i);
            }

            if (i < n - m) {
                tHash = (base * (tHash -
                        text.charAt(i) * h) +
                        text.charAt(i + m)) % mod;

                if (tHash < 0) tHash += mod;
            }
        }
    }
}
