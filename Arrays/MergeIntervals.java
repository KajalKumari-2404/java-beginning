
import java.util.Arrays;

public class MergeIntervals {
    public static void main(String[] args) {

        int[][] intervals = {
            {1, 4},
            {3, 5},
            {7, 9}
        };

        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        int[][] result = new int[intervals.length][2];

        int index = 0;

        result[index] = intervals[0];

        for (int i = 1; i < intervals.length; i++) {

            if (intervals[i][0] <= result[index][1]) {

                result[index][1] =
                    Math.max(result[index][1], intervals[i][1]);

            } else {

                index++;
                result[index] = intervals[i];
            }
        }

        for (int i = 0; i <= index; i++) {
            System.out.println(
                "[" + result[i][0] + ", " + result[i][1] + "]"
            );
        }
    }
}

