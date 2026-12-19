class Solution {
    public String reorganizeString(String s) {

        class Pair {
            char first;
            int second;

            Pair(char ch, int freq) {
                first = ch;
                second = freq;
            }
        }

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.second, a.second)
        );

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            pq.offer(new Pair(entry.getKey(), entry.getValue()));
        }

        StringBuilder sb = new StringBuilder();
        sb.append('A');


            while (!pq.isEmpty()) {

                Pair p = pq.poll();

                if (sb.charAt(sb.length() - 1) != p.first) {
                    sb.append(p.first);
                    if(p.second-1>0) pq.offer(new Pair(p.first, p.second - 1));
                    
                } else {

                   if(!pq.isEmpty()){
                   
                   Pair q = pq.poll();

                    sb.append(q.first);
                    if(q.second-1>0) pq.offer(new Pair(q.first, q.second - 1));
                    pq.offer(p);

                   }

                   else{
                    return "";
                   }
                }
            }
        

       sb.deleteCharAt(0);

        return sb.toString();
    }
}