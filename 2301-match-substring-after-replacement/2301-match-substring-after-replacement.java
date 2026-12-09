class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // Step 1: Initialize the lookup table for ASCII characters (0-127)
        boolean[][] isMapped = new boolean[128][128];
        
        // Populate the valid directional replacements
        for (char[] mapping : mappings) {
            char oldChar = mapping[0];
            char newChar = mapping[1];
            isMapped[oldChar][newChar] = true;
        }
        
        int sLen = s.length();
        int subLen = sub.length();
        
        // Step 2: Try to match 'sub' starting at every possible index in 's'
        for (int i = 0; i <= sLen - subLen; i++) {
            if (canMatch(s, sub, i, isMapped)) {
                return true;
            }
        }
        
        return false;
    }
    
    private boolean canMatch(String s, String sub, int start, boolean[][] isMapped) {
        for (int j = 0; j < sub.length(); j++) {
            char subChar = sub.charAt(j);
            char sChar = s.charAt(start + j);
            
            // Characters must be identical OR a valid replacement must exist
            if (subChar != sChar && !isMapped[subChar][sChar]) {
                return false;
            }
        }
        return true;
    }
}
