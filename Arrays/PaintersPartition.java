
public class PaintersPartition {
    public static void main(String[] args) {

        int[] boards = {10, 20, 30, 40};
        int k = 2;

        int low = 0, high = 0;

        for (int x : boards) {
            low = Math.max(low, x);
            high += x;
        }

        while (low < high) {
            int mid = low + (high - low) / 2;

            int painters = 1, sum = 0;

            for (int x : boards) {
                if (sum + x > mid) {
                    painters++;
                    sum = x;
                } else {
                    sum += x;
                }
            }

            if (painters <= k)
                high = mid;
            else
                low = mid + 1;
        }

        System.out.println(low);
    }
}
