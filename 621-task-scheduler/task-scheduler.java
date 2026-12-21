
class Solution {
    public int leastInterval(char[] tasks, int n) {

        // Stores task character and its remaining frequency
        class Pair {
            char process;
            int freq;

            Pair(char process, int freq) {
                this.process = process;
                this.freq = freq;
            }
        }

        // Count frequency of each task
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : tasks) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Max heap: task with highest frequency comes first
        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.freq, a.freq)
        );

        // Add all unique tasks to the heap
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            pq.offer(new Pair(entry.getKey(), entry.getValue()));
        }

        ArrayList<Pair> list = new ArrayList<>(); // Temporarily stores cooling tasks
        ArrayList<Character> ans = new ArrayList<>(); // Stores execution order

        while (!pq.isEmpty()) {

            Pair p = pq.poll();

            // Find the most recent execution of this task
            int last = ans.lastIndexOf(p.process);

            // Execute if task has never run or cooldown is complete
            if (last == -1 || (ans.size() - 1) - last >= n) {

                ans.add(p.process);

                // Reinsert task if it still has remaining occurrences
                if (p.freq - 1 > 0) {
                    pq.offer(new Pair(p.process, p.freq - 1));
                }

            } else {

                // Task is still cooling down
                list.add(p);

                boolean scheduled = false;

                // Search for another task that can be executed
                while (!pq.isEmpty()) {

                    Pair q = pq.poll();

                    int lastIndex = ans.lastIndexOf(q.process);

                    if (lastIndex == -1 ||
                        (ans.size() - 1) - lastIndex >= n) {

                        ans.add(q.process);
                        scheduled = true;

                        // Reinsert if more occurrences remain
                        if (q.freq - 1 > 0) {
                            pq.offer(new Pair(q.process, q.freq - 1));
                        }

                        break;

                    } else {
                        // This task is also cooling down
                        list.add(q);
                    }
                }

                // Add an idle slot if no task was available
                if (!scheduled) {
                    ans.add(' ');
                }

                // Restore temporarily removed tasks to the heap
                for (int i = 0; i < list.size(); i++) {
                    pq.offer(list.get(i));
                }

                list.clear();
            }
        }

        return ans.size();
    }
}
