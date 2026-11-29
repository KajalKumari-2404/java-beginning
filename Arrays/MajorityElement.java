
public class MajorityElement {
    public static void main(String[] args) {

        int[] arr = {5, 5, 2, 5, 3, 5, 5};

        int count = 0;
        int candidate = 0;

        for (int i = 0; i < arr.length; i++) {

            if (count == 0) {
                candidate = arr[i];
            }

            if (arr[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        System.out.println("Majority Element: " + candidate);
    }
}
