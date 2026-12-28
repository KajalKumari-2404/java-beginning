// public class MaxConsecutiveOnes {
//     public static void main(String[] args) {
//         int[] arr = {1, 1, 0, 1, 1, 1};
//         int count = 0, max = 0;

//         for (int n : arr) {
//             if (n == 1)
//                 count++;
//             else
//                 count = 0;

//             max = Math.max(max, count);
//         }

//         System.out.println("Maximum Ones: " + max);
//     }
// }


// public class LargestElement {
//     public static void main(String[] args) {

//         int[] arr = {10, 25, 5, 40, 15};

//         int max = arr[0];

//         for (int i = 1; i < arr.length; i++) {
//             if (arr[i] > max) {
//                 max = arr[i];
//             }
//         }

//         System.out.println(max);
//     }
// }



public class SecondLargest {
    public static void main(String[] args) {

        int[] arr = {10, 25, 5, 40, 15};

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > largest) {
                second = largest;
                largest = arr[i];
            }
            else if (arr[i] > second && arr[i] != largest) {
                second = arr[i];
            }
        }

        System.out.println("Second Largest: " + second);
    }
}