class Solution {
    public ListNode mergeKLists(ListNode[] lists) {

        class Pair {
            int val;
            ListNode node;

            Pair(int val, ListNode node) {
                this.val = val;
                this.node = node;
            }
        }

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );

        // Insert first node of every linked list
        for (int i = 0; i < lists.length; i++) {
            if (lists[i] != null) {
                pq.offer(new Pair(lists[i].val, lists[i]));
            }
        }

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        while (!pq.isEmpty()) {

            Pair p = pq.poll();

            // Save next node before modifying links
            ListNode nextNode = p.node.next;

            // Attach existing node
            temp.next = p.node;
            temp = temp.next;

            // Insert next node from the same list
            if (nextNode != null) {
                pq.offer(new Pair(nextNode.val, nextNode));
            }
        }

        return dummy.next;
    }
}