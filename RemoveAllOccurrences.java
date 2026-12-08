
public class RemoveAllOccurrences {
    public static void main(String[] args) {

        String s = "daabcbaabcbc";
        String part = "abc";

        while (s.contains(part)) {
            s = s.replaceFirst(part, "");
        }

        System.out.println(s);
    }
}

