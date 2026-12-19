class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int targetLen = s.length();
        int currentLen = 0;

        for (int i = 0; i < words.length; i++) {
            currentLen += words[i].length();

            if (currentLen > targetLen) {
                return false;
            }

            if (currentLen == targetLen) {
                StringBuilder prefix = new StringBuilder(targetLen);
                for (int j = 0; j <= i; j++) {
                    prefix.append(words[j]);
                }
                return prefix.toString().equals(s);
            }
        }

        return false;
    }
}
