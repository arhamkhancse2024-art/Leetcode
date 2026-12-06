import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        // Step 1: Build the graph and track degrees
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }
        
        // Step 2: Find the starting node
        int startNode = pairs[0][0]; // Default fallback
        for (int node : graph.keySet()) {
            if (outDegree.getOrDefault(node, 0) - inDegree.getOrDefault(node, 0) == 1) {
                startNode = node;
                break;
            }
        }
        
        // Step 3: Hierholzer's Algorithm (Iterative DFS)
        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);
        
        while (!stack.isEmpty()) {
            int curr = stack.peek();
            if (graph.containsKey(curr) && !graph.get(curr).isEmpty()) {
                // Visit the next available edge
                stack.push(graph.get(curr).pollFirst());
            } else {
            
                path.add(stack.pop());
            }
        }
        
        int[][] result = new int[pairs.length][2];
        int idx = 0;
        for (int i = path.size() - 1; i > 0; i--) {
            result[idx][0] = path.get(i);
            result[idx][1] = path.get(i - 1);
            idx++;
        }
        
        return result;
    }
}
