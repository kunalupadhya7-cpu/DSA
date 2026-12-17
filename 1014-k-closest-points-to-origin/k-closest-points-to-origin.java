
class Solution {
    public int[][] kClosest(int[][] points, int k) {

        class Pair {
            double first;
            int[] second;

            Pair(double distance, int[] point) {
                first = distance;
                second = point;
            }
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
                (a, b) -> {
                    return Double.compare(b.first, a.first);
                });

        for (int i = 0; i < points.length; i++) {

            int x = points[i][0];
            int y = points[i][1];

            double distance = Math.sqrt(
                    Math.pow(x, 2) + Math.pow(y, 2));

            pq.offer(new Pair(distance, points[i]));

            if (pq.size() > k) {
                pq.poll();
            }

        }

        int[][] ans = new int[k][2];

        for (int i = 0; i < k; i++) {
            ans[i] = pq.poll().second;
        }

        return ans;
    }
}
