import java.util.*;

class Solution {
  
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
     
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

       
        for (List<Integer> pair : pairs) {
            int rootX = find(pair.get(0));
            int rootY = find(pair.get(1));
            if (rootX != rootY) {
                parent[rootX] = rootY;
            }
        }

        Map<Integer, PriorityQueue<Character>> componentMap = new HashMap<>();
        char[] chars = s.toCharArray();
        
        for (int i = 0; i < n; i++) {
            int root = find(i);
            componentMap.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(chars[i]);
        }

        for (int i = 0; i < n; i++) {
            int root = find(i);
            chars[i] = componentMap.get(root).poll(); 
        }

        return new String(chars);
    }
    private int find(int x) {
        if (parent[x] == x) {
            return x;
        }
        return parent[x] = find(parent[x]); // Path compression
    }
}
