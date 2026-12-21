class Solution {
    private int n1, n2;
    private String s1, s2;
    // diff ranges from -999 to +999 (offset by +999 to index 0..1998)
    private static final int OFFSET = 999;
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        this.memo = new Boolean[n1 + 1][n2 + 1][2 * OFFSET + 1];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        int dIdx = diff + OFFSET;
        if (dIdx < 0 || dIdx >= memo[0][0].length) {
            return false;
        }
        if (memo[i][j][dIdx] != null) {
            return memo[i][j][dIdx];
        }

        boolean ans = false;

        // Case 1: s1[i] is a digit -> parse up to 3 consecutive digits
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < Math.min(i + 3, n1); k++) {
                char c = s1.charAt(k);
                if (!Character.isDigit(c)) {
                    break;
                }
                num = num * 10 + (c - '0');
                if (dfs(k + 1, j, diff + num)) {
                    ans = true;
                    break;
                }
            }
        }
        // Case 2: s2[j] is a digit -> parse up to 3 consecutive digits
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < Math.min(j + 3, n2); k++) {
                char c = s2.charAt(k);
                if (!Character.isDigit(c)) {
                    break;
                }
                num = num * 10 + (c - '0');
                if (dfs(i, k + 1, diff - num)) {
                    ans = true;
                    break;
                }
            }
        }
        // Case 3: Neither pointer is on a digit
        else {
            if (diff > 0 && j < n2) {
                ans = dfs(i, j + 1, diff - 1);
            } else if (diff < 0 && i < n1) {
                ans = dfs(i + 1, j, diff + 1);
            } else if (diff == 0 && i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(i + 1, j + 1, 0);
            }
        }

        return memo[i][j][dIdx] = ans;
    }
}
