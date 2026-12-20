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

        for (int i = 0; i < lists.length; i++) {
            if (lists[i] != null)
                pq.offer(new Pair(lists[i].val, lists[i]));
        }

        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        while (!pq.isEmpty()) {

            Pair p = pq.poll();

            ListNode newNode = new ListNode(p.val);

            temp.next = newNode;
            temp = temp.next;

            if (p.node.next != null)
                pq.offer(new Pair(p.node.next.val, p.node.next));
        }

        return dummy.next;
    }
}