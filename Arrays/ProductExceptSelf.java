
public class ProductExceptSelf {
    public static void main(String[] args) {

        int[] nums = {2, 3, 4};
        int n = nums.length;

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {

            int product = 1;

            for (int j = 0; j < n; j++) {

                if (i != j) {
                    product = product * nums[j];
                }
            }

            result[i] = product;
        }

        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }
}

