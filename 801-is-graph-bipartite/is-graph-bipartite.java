
class Solution {

    public boolean isBipartite(int[][] graph) {

        int n = graph.length;

        int[] arr = new int[n];
        Arrays.fill(arr, 0);

        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {

            if (arr[i] == 0) {
                arr[i] = 1;
                q.offer(i);
            }

            while (!q.isEmpty()) {

                int node = q.poll();

                for (int nei : graph[node]) {

                    if (arr[nei] == 0) {

                        if (arr[node] == 1) {
                            arr[nei] = 2;
                        }
                        else {
                            arr[nei] = 1;
                        }

                        q.offer(nei);
                    }

                    else {

                        if (arr[nei] == 1 && arr[node] == 1)
                            return false;

                        if (arr[nei] == 2 && arr[node] == 2)
                            return false;
                    }
                }
            }
        }

        return true;
    }
}
