/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null) {
            return null;
        }

        // Your code goes here
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
        for (ListNode node : lists) {
            if (node != null) {
                pq.add(node);
            }
        }

        // New return list
        ListNode sentinel = new ListNode();
        ListNode tail = sentinel;

        while (!pq.isEmpty()) {
            ListNode currMin = pq.remove();
            if (currMin.next != null) {
                pq.add(currMin.next);
            }

            // add currMin to new list
            currMin.next = null;
            tail.next = currMin;
            tail = currMin;
        }

        return sentinel.next;
    }
}
