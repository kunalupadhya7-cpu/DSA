class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        class Pair {
            int first;
            int second;

            Pair(int f, int s) {
                first = f;
                second = s;
            }
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        PriorityQueue<Pair> pq = new PriorityQueue<>(
                (a, b) -> {
                    return a.second - b.second;
                }); // min heap on frequency of elements 


        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        } // O(n)

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            pq.offer(new Pair(entry.getKey(), entry.getValue()));

            if (pq.size() > k) {
                pq.poll();
            } 

        }  // O(n log(k) )

        int[] arr = new int[k];

        for (int i = 0; i < k; i++) {
            arr[i] = pq.poll().first;
        }

        return arr;
    }
} // overall O( n log(k)) << previous sol O( n log(n ))