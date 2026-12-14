import java.util.Arrays;

class Solution {
    public int countPyramids(int[][] grid) {
     
        return countDir(grid, false) + countDir(grid, true);
    }

    private int countDir(int[][] grid, boolean inverse) {
        int m = grid.length;
        int n = grid[0].length;
        
        int[] prev = new int[n];
        int[] curr = new int[n];
        int ans = 0;

        int start = inverse ? 0 : m - 1;
        int end = inverse ? m : -1;
        int step = inverse ? 1 : -1;

        for (int r = start; r != end; r += step) {
            for (int c = 0; c < n; ++c) {
                if (grid[r][c] == 0) {
                    curr[c] = 0; 
                } else if (c == 0 || c == n - 1) {
                    curr[c] = 1;
                } else {
                  
                    curr[c] = 1 + Math.min(prev[c - 1], Math.min(prev[c], prev[c + 1]));
                }

                if (curr[c] > 1) {
                    ans += curr[c] - 1;
                }
            }
            System.arraycopy(curr, 0, prev, 0, n);
        }

        return ans;
    }
}
