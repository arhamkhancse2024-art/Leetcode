import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int rows = land.length;
        int cols = land[0].length;
        List<int[]> ans = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                // Check if (r, c) is the top-left corner of a farmland rectangle
                if (land[r][c] == 1 
                    && (r == 0 || land[r - 1][c] == 0) 
                    && (c == 0 || land[r][c - 1] == 0)) {
                    
                    int r2 = r;
                    int c2 = c;

                    // Expand right to find bottom-right column
                    while (c2 + 1 < cols && land[r][c2 + 1] == 1) {
                        c2++;
                    }
                    // Expand down to find bottom-right row
                    while (r2 + 1 < rows && land[r2 + 1][c] == 1) {
                        r2++;
                    }

                    ans.add(new int[]{r, c, r2, c2});
                    
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
