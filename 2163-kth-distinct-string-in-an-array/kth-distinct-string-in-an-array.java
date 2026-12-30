import java.util.*;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        LinkedHashMap<String,Integer> map = new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {
        
        String str = arr[i];
        map.put(str ,map.getOrDefault(str,0)+1);

        }

        Iterator<Map.Entry<String,Integer>> it = map.entrySet().iterator();
        while (it.hasNext()) {

            Map.Entry<String,Integer> entry = it.next();
            String str = entry.getKey();
            int value = entry.getValue();

            if(value>1) it.remove();

         }

            if(map.size()<k) return "";
             
             String ans="";
             int r=0;

            for(String s : map.keySet()){
                ans=s;
                r++;
                if(r==k) break;

            }


       return ans;
    }
}