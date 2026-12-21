// import java.util.*;

public class NQueens {
    static void solve(int n, int row, boolean[] col, boolean[] d1, boolean[] d2) {
        if (row == n) {
            System.out.println("Solution found");
            return;
        }

        for (int c = 0; c < n; c++) {
            int a = row - c + n - 1, b = row + c;

            if (!col[c] && !d1[a] && !d2[b]) {
                col[c] = d1[a] = d2[b] = true;
                solve(n, row + 1, col, d1, d2);
                col[c] = d1[a] = d2[b] = false;
            }
        }
    }

    public static void main(String[] args) {
        int n = 4;
        solve(n, 0, new boolean[n], new boolean[2*n-1], new boolean[2*n-1]);
    }
}
