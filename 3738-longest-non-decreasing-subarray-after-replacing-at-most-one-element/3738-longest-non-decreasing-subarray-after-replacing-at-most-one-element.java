class Solution {
    public int longestSubarray(int[] arr) {
        int len = arr.length, best = 1;
        int[] incEnd = new int[len], incStart = new int[len];
        for (int k = 0; k < len; k++) {
            incEnd[k] = (k > 0 && arr[k - 1] <= arr[k]) ? incEnd[k - 1] + 1 : 1;
            best = Math.max(best, Math.min(len, incEnd[k] + 1));
        }
        for (int k = len - 1; k >= 0; k--) {
            incStart[k] = (k + 1 < len && arr[k] <= arr[k + 1]) ? incStart[k + 1] + 1 : 1;
        }
        for (int k = 1; k < len - 1; k++) {
            if (arr[k - 1] <= arr[k + 1]) best = Math.max(best, incEnd[k - 1] + 1 + incStart[k + 1]);
        }
        return best;
    }
}
