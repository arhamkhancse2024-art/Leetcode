import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            cnt[c - 'a']++;
        }
        Arrays.sort(cnt);
        int deletions = 0;
        for (int i = 0; i + k < 26; i++) {
            deletions += cnt[i];
        }
        return deletions;
    }
}
