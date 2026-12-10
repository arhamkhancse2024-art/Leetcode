import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        // Map to keep track of value -> index
        Map<Integer, Integer> valueToIndex = new HashMap<>(n);
        
        // Populate the map with original elements and their indices
        for (int i = 0; i < n; i++) {
            valueToIndex.put(nums[i], i);
        }
        
        // Process each operation sequentially
        for (int[] op : operations) {
            int oldValue = op[0];
            int newValue = op[1];
            
            // Get the position of the old value in the array
            int targetIndex = valueToIndex.get(oldValue);
            
            // Update the element in the array
            nums[targetIndex] = newValue;
            
            // Update the tracker map
            valueToIndex.put(newValue, targetIndex);
            // Optional: valueToIndex.remove(oldValue); 
        }
        
        return nums;
    }
}
