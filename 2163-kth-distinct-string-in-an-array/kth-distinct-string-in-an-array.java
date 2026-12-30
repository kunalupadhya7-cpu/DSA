class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {

            String str = arr[i];
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        LinkedHashSet<String> remove = new LinkedHashSet<>();

        for (Map.Entry<String, Integer> entry : map.entrySet()) {

            String str = entry.getKey();
            int value = entry.getValue();

            if (value > 1) remove.add(str);
        }

        for (String str : remove) {
            map.remove(str);
        }

        if (map.size() < k) return "";

        String ans = "";
        int r = 0;

        for (String s : map.keySet()) {
            ans = s;
            r++;

            if (r == k) break;
        }

        return ans;
    }
}