class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {

        int n = profits.length;

        class Pair {
            int first;
            int second;

            Pair(int Profit, int Capital) {
                first = Profit;
                second = Capital;
            }
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
                (a, b) -> {
                    if (a.first != b.first)
                        return Integer.compare(b.first, a.first);
                    return Integer.compare(a.second, b.second);
                });

        for (int i = 0; i < n; i++) {
            pq.offer(new Pair(profits[i], capital[i]));
        }

        int count = 0;
        List<Pair> list = new ArrayList<>();

        while ( count < k   && !pq.isEmpty()  ) {

            Pair p = pq.poll();

            if (p.second <= w) {
                w += p.first;
                count++;

                for (Pair q : list) {
                    pq.offer(q);
                }

                list.clear();
            } 
            else {
                list.add(p);
            }
        }

        return w;
    }
}