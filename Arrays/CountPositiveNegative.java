// Initialization
// package Arrays;

// public class ArrayBasics {
//     public static void main(String[] args) {
//         int[] x = {6,19,7,69,9,171,5};
//         // indexing
//         System.out.println(x[5]); // access element
//         // updating elements  (mutability means change karna)
//         x[3] = 89;
//         System.out.println(x[3]);
//     }
// }



// second method

// package Arrays;

// public class ArrayBasics {

//     public static void main(String[] args) {
//         int[] arr = new int[4]; // 4 size ka array (0-3)
//         arr[0] = 10;
//         arr[1] = 12;
//         arr[2] = 15;
//         arr[3] = 20;
        
//     }
// }



// public class ArrayBasics {
//     public static void main(String[] args) {
//         int[] arr = {10, 20, 30, 40, 50};

//         for (int i = 0; i < arr.length; i++)
//             System.out.println(arr[i]);
//     }
// }



// public class SumArray {
//     public static void main(String[] args) {
//         int[] arr = {1, 2, 3, 4, 5};
//         int sum = 0;

//         for (int n : arr)
//             sum += n;

//         System.out.println(sum);
//     }
// }


// public class MaximumArray {
//     public static void main(String[] args) {
//         int[] arr = {10, 50, 20, 80, 30};
//         int max = arr[0];

//         for (int n : arr)
//             if (n > max) max = n;

//         System.out.println(max);
//     }
// }


// public class ReverseArray {
//     public static void main(String[] args) {
//         int[] arr = {1, 2, 3, 4, 5};

//         for (int i = arr.length - 1; i >= 0; i--)
//             System.out.print(arr[i] + " ");
//     }
// }


// public class MinimumArray {
//     public static void main(String[] args) {
//         int[] arr = {10, 5, 20, 3, 15};
//         int min = arr[0];

//         for (int n : arr) {
//             if (n < min)
//                 min = n;
//         }

//         System.out.println("Minimum: " + min);
//     }
// }


// public class SearchArray {
//     public static void main(String[] args) {
//         int[] arr = {10, 20, 30, 40};
//         int target = 30;

//         for (int i = 0; i < arr.length; i++) {
//             if (arr[i] == target) {
//                 System.out.println("Found at index: " + i);
//                 return;
//             }
//         }

//         System.out.println("Not Found");
//     }
// }



// public class CountPositiveNegative {
//     public static void main(String[] args) {
//         int[] arr = {2, -3, 5, -1, 0, 8};
//         int pos = 0, neg = 0;

//         for (int n : arr) {
//             if (n > 0) pos++;
//             else if (n < 0) neg++;
//         }

//         System.out.println("Positive: " + pos);
//         System.out.println("Negative: " + neg);
//     }
// }