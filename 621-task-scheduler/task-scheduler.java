
class Solution {
    public int leastInterval(char[] tasks, int n) {

        HashMap<Character, Integer> map = new HashMap<>();
        int count = 0;

        for (char ch : tasks) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
            count = Math.max(count, map.get(ch));
        }

        int ans = (count - 1) * (n + 1);

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == count) {
                ans++;
            }
        }

        return Math.max(tasks.length, ans);
    }
}
