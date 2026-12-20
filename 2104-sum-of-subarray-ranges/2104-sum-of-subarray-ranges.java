import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sum = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Subtract contribution of each element as a subarray minimum
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] >= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                sum -= (long) nums[mid] * (mid - left) * (right - mid);
            }
            stack.push(i);
        }

        stack.clear();

        // 2. Add contribution of each element as a subarray maximum
        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] <= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                sum += (long) nums[mid] * (mid - left) * (right - mid);
            }
            stack.push(i);
        }

        return sum;
    }
}
