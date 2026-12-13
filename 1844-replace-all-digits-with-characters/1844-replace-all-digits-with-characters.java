class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        
        // Loop through odd indices
        for (int i = 1; i < chars.length; i += 2) {
            // chars[i] - '0' converts the digit character to an integer
            chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
        }
        
        return String.valueOf(chars);
    }
}
