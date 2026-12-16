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
            (a, b) -> Integer.compare(b.second, a.second)
        );

        ArrayList<Integer> list = new ArrayList<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int x = entry.getKey();
            int y = entry.getValue();

            Pair p = new Pair(x, y);
            pq.add(p);
        }

        for (int i = 0; i < k; i++) {
            Pair p = pq.poll();
            list.add(p.first);
        }

        int [] arr = new int [list.size()];
        for(int i=0;i<list.size();i++){
            arr[i]=list.get(i);
        }
            
         return arr;
    }
}