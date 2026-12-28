class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int l = Math.max(0, i - v);
                int r = Math.min(n - 1, i + v);
                diff[l]++;
                if (r + 1 < n) {
                    diff[r + 1]--;
                }
            }
        }

        int lit = 0;
        int unlitStreak = 0;
        int ans = 0;

        for (int d : diff) {
            lit += d;
            if (lit == 0) {
                unlitStreak++;
            } else {
                ans += (unlitStreak + 2) / 3;
                unlitStreak = 0;
            }
        }

        ans += (unlitStreak + 2) / 3;
        return ans;
    }
}
