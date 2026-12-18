
public class AllocateMinimumPages {

    static int allocate(int[] arr, int m) {
        int low = 0, high = 0;

        for (int pages : arr) {
            low = Math.max(low, pages);
            high += pages;
        }

        while (low < high) {
            int mid = low + (high - low) / 2;

            int students = 1, sum = 0;

            for (int pages : arr) {
                if (sum + pages > mid) {
                    students++;
                    sum = pages;
                } else {
                    sum += pages;
                }
            }

            if (students <= m)
                high = mid;
            else
                low = mid + 1;
        }

        return low;
    }

    public static void main(String[] args) {
        int[] arr = {12, 34, 67, 90};
        int m = 2;

        System.out.println(allocate(arr, m));
    }
}
