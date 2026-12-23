class Solution {

    int ans = 0;

    public int findCircleNum(int[][] isConnected) {

        int n = isConnected.length;

        List<List<Integer>> adj = new ArrayList<>();

        // Build adjacency list
        for (int i = 0; i < n; i++) {

            adj.add(new ArrayList<>());

            for (int j = 0; j < n; j++) {

                if (isConnected[i][j] == 1 && i != j) {
                    adj.get(i).add(j);
                }
            }
        }

        boolean[] vis = new boolean[n];

        // Count connected components
        for (int i = 0; i < n; i++) {

            if (!vis[i]) {
                dfs(i, adj, vis);
                ans++;
            }
        }

        return ans;
    }

    public void dfs(int node, List<List<Integer>> adj, boolean[] vis) {

        vis[node] = true;

        for (int nei : adj.get(node)) {

            if (!vis[nei]) {
                dfs(nei, adj, vis);
            }
        }
    }
}