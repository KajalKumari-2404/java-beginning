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