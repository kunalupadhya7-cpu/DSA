class Solution {
    public List<String> topKFrequent(String[] words, int k) {
    
    class Pair {
        String first;
        int second ;

        Pair(String f, int s ){
           first = f;
           second = s;
        }
    }
    HashMap<String,Integer> map = new HashMap<>();

    PriorityQueue<Pair> pq = new PriorityQueue<>(
        (a,b)->{
            if(a.second!=b.second) return a.second-b.second;

            return b.first.compareTo(a.first);

        }
    );

    for(String str: words ){
        map.put(str,map.getOrDefault(str,0)+1);
    }

    for(Map.Entry<String,Integer> entry: map.entrySet()){

        pq.offer(new Pair(entry.getKey(),entry.getValue()));

        if(pq.size()>k){
            pq.poll();
        }
    }

    List<String> list = new ArrayList<>();

    for(int i=0;i<k;i++){
        list.add(pq.poll().first);
    } 
       
       Collections.reverse(list);

       return list;

      
    }
}