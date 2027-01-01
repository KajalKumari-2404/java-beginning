public class LengthOfLastWord {
    public static void main(String[] args) {
        String s = "Hello World";
        String[] a = s.trim().split("\\s+");

        System.out.println(a[a.length - 1].length());
    }
}
