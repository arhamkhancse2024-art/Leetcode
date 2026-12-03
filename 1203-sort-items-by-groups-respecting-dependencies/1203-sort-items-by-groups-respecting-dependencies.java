import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Step 1: Assign unique groups to group-less items (-1)
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId;
                groupId++;
            }
        }

        // Step 2: Initialize adjacency lists and in-degree arrays
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[groupId];
        for (int i = 0; i < groupId; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Step 3: Build the graphs
        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                // Item-level dependency
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // Group-level dependency
                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Perform topological sort on items and groups
        List<Integer> allItems = new ArrayList<>();
        for (int i = 0; i < n; i++) allItems.add(i);

        List<Integer> allGroups = new ArrayList<>();
        for (int i = 0; i < groupId; i++) allGroups.add(i);

        List<Integer> sortedItems = topoSort(allItems, itemGraph, itemIndegree);
        List<Integer> sortedGroups = topoSort(allGroups, groupGraph, groupIndegree);

        // If a cycle is detected in either sort, return an empty array
        if (sortedItems.isEmpty() || sortedGroups.isEmpty()) {
            return new int[0];
        }

        // Step 5: Group the sorted items together
        Map<Integer, List<Integer>> orderWithinGroup = new HashMap<>();
        for (int item : sortedItems) {
            orderWithinGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // Step 6: Concatenate results based on the sorted group order
        int[] result = new int[n];
        int idx = 0;
        for (int g : sortedGroups) {
            if (orderWithinGroup.containsKey(g)) {
                for (int item : orderWithinGroup.get(g)) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    // Helper function for Kahn's Algorithm
    private List<Integer> topoSort(List<Integer> nodes, List<List<Integer>> graph, int[] indegree) {
        Queue<Integer> queue = new LinkedList<>();
        for (int node : nodes) {
            if (indegree[node] == 0) {
                queue.offer(node);
            }
        }

        List<Integer> ordered = new ArrayList<>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            ordered.add(curr);
            for (int neighbor : graph.get(curr)) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return ordered.size() == nodes.size() ? ordered : new ArrayList<>();
    }
}
