class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        // 0 = uncolored, 1 & -1 = two colors
        int[] color = new int[n];
        for (int i = 0; i < n; i++) {
            if (color[i] == 0) {
                if (!dfs(i, 1, color, graph)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean dfs(int node, int c, int[] color, int[][] graph) {
        color[node] = c;
        for (int i : graph[node]) {
            if (color[i] == c)
                return false; // same color conflict
            if (color[i] == 0) {
                if (!dfs(i, -c, color, graph)) {
                    return false;
                }
            }
        }
        return true;
    }
}