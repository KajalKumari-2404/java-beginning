// import java.util.Arrays;

public class MedianOfTwoSortedArrays {
    public static void main(String[] args) {

        int[] nums1 = {1, 3};
        int[] nums2 = {2};

        int n = nums1.length;
        int m = nums2.length;

        int[] arr = new int[n + m];

        int i = 0, j = 0, k = 0;

        while (i < n && j < m) {
            if (nums1[i] < nums2[j]) {
                arr[k++] = nums1[i++];
            } else {
                arr[k++] = nums2[j++];
            }
        }

        while (i < n) {
            arr[k++] = nums1[i++];
        }

        while (j < m) {
            arr[k++] = nums2[j++];
        }

        int total = arr.length;

        if (total % 2 == 1) {
            System.out.println(arr[total / 2]);
        } else {
            double median = (arr[total / 2 - 1] + arr[total / 2]) / 2.0;
            System.out.println(median);
        }
    }
}