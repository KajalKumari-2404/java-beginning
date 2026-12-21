import java.util.*;

public class CombinationSumII {

    static void solve(int[] arr, int target, int index, List<Integer> path) {
        if (target == 0) {
            System.out.println(path);
            return;
        }

        for (int i = index; i < arr.length; i++) {
            if (i > index && arr[i] == arr[i - 1]) continue;
            if (arr[i] > target) break;

            path.add(arr[i]);
            solve(arr, target - arr[i], i + 1, path);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] arr = {10, 1, 2, 7, 6, 1, 5};
        Arrays.sort(arr);

        solve(arr, 8, 0, new ArrayList<>());
    }
}
