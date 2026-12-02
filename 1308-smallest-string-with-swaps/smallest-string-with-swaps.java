import java.util.*;

class Solution {
    private static class UnionFind {
        int[] parent;
        int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) return;

            if (rank[rootA] < rank[rootB]) {
                parent[rootA] = rootB;
            } else if (rank[rootA] > rank[rootB]) {
                parent[rootB] = rootA;
            } else {
                parent[rootB] = rootA;
                rank[rootA]++;
            }
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        UnionFind uf = new UnionFind(n);

        for (List<Integer> pair : pairs) {
            uf.union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Integer>> componentIndices = new HashMap<>();
        Map<Integer, List<Character>> componentChars = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = uf.find(i);
            componentIndices.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
            componentChars.computeIfAbsent(root, k -> new ArrayList<>()).add(s.charAt(i));
        }

        char[] result = new char[n];
        for (int root : componentIndices.keySet()) {
            List<Integer> indices = componentIndices.get(root);
            List<Character> chars = componentChars.get(root);

            Collections.sort(indices);
            Collections.sort(chars);

            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }
}