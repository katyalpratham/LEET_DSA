import java.util.*;

class Solution {
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        
        // 1. Initialize Union-Find structure
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // 2. Union connected indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // 3. Group characters by their root parent into a Min-Heap
        Map<Integer, PriorityQueue<Character>> components = new HashMap<>();
        char[] chars = s.toCharArray();
        
        for (int i = 0; i < n; i++) {
            int root = find(i);
            components.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(chars[i]);
        }

        // 4. Reconstruct the lexicographically smallest string
        for (int i = 0; i < n; i++) {
            int root = find(i);
            chars[i] = components.get(root).poll();
        }

        return new String(chars);
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // Path compression
        }
        return parent[x];
    }

    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
}
