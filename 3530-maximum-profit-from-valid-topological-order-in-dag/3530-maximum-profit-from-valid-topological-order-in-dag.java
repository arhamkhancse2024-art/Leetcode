import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] need = new int[n];
        for (int[] edge : edges) {
            need[edge[1]] |= (1 << edge[0]);
        }

        int fullMask = 1 << n;
        int[] dp = new int[fullMask];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < fullMask; mask++) {
            int cur = dp[mask];
            if (cur == -1) continue;

            int pos = Integer.bitCount(mask) + 1;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) continue;
                if ((mask & need[i]) == need[i]) {
                    int nextMask = mask | (1 << i);
                    int cand = cur + score[i] * pos;
                    if (cand > dp[nextMask]) {
                        dp[nextMask] = cand;
                    }
                }
            }
        }

        return dp[fullMask - 1];
    }
}
