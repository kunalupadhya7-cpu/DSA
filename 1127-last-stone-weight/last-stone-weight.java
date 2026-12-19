class Solution {
    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> pq = new PriorityQueue<>( (a,b)->(b-a));
            
        for (int num : stones) {
            pq.offer(num);
        }

        while (pq.size() > 1) {

            int y = pq.poll();
            int x = pq.poll();

            if (y > x) {
                pq.offer(y - x);
            }
        }

        return pq.isEmpty() ? 0 : pq.poll();
    }
}