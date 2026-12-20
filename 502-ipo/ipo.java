class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {

        int n = profits.length;
        int[][] arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            arr[i][0] = capital[i];
            arr[i][1] = profits[i];
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(arr[b][1], arr[a][1])
        );

        int idx = 0;
        int count = 0;

        while (count < k) {

            while (idx < n && arr[idx][0] <= w) {
                pq.offer(idx);
                idx++;
            }

            if (pq.isEmpty()) {
                break;
            }

            int index = pq.poll();
            w += arr[index][1];
            count++;
        }

        return w;
    }
}