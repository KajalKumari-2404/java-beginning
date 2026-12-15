
public class PeakIndexInMountainArray {
    public static void main(String[] args) {

        int[] arr = {0, 2, 5, 3, 1};

        int left = 0, right = arr.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] < arr[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        System.out.println(left);
    }
}
