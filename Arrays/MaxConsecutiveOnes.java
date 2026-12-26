public class MaxConsecutiveOnes {
    public static void main(String[] args) {
        int[] arr = {1, 1, 0, 1, 1, 1};
        int count = 0, max = 0;

        for (int n : arr) {
            if (n == 1)
                count++;
            else
                count = 0;

            max = Math.max(max, count);
        }

        System.out.println("Maximum Ones: " + max);
    }
}
