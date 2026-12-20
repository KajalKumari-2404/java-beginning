import java.util.*;

public class CombinationSum {

    static void solve(int[] arr, int target, int index, List<Integer> path) {
        if (target == 0) {
            System.out.println(path);
            return;
        }

        for (int i = index; i < arr.length; i++) {
            if (arr[i] <= target) {
                path.add(arr[i]);
                solve(arr, target - arr[i], i, path);
                path.remove(path.size() - 1);
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 6, 7};
        int target = 7;

        solve(arr, target, 0, new ArrayList<>());
    }
}
