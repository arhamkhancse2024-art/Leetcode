class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        // Calculate LCMs using long to prevent integer overflow
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);
        
        // Define the binary search range based on constraints
        long low = 1;
        long high = 2_000_000_000L; 
        long result = 0;
        
        while (low <= high) {
            long mid = low + (high - low) / 2;
            
            // Inclusion-Exclusion Principle formula
            long count = (mid / a) + (mid / b) + (mid / c) 
                       - (mid / ab) - (mid / ac) - (mid / bc) 
                       + (mid / abc);
            
            if (count >= n) {
                result = mid; // Candidate solution found, try to find a smaller one
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        
        return (int) result;
    }
    
    // Helper method to compute Greatest Common Divisor (GCD)
    private long gcd(long x, long y) {
        if (y == 0) return x;
        return gcd(y, x % y);
    }
    
    // Helper method to compute Least Common Multiple (LCM)
    private long lcm(long x, long y) {
        return (x * y) / gcd(x, y);
    }
}
