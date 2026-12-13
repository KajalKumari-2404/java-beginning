
public class ReverseWordsInString {
    public static void main(String[] args) {

        String s = "the sky is blue";

        String[] words = s.trim().split("\\s+");

        String result = "";

        for (int i = words.length - 1; i >= 0; i--) {
            result += words[i] + " ";
        }

        System.out.println(result.trim());
    }
}
