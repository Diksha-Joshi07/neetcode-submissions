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
        if(lists.length == 0) return null;
        
        PriorityQueue<ListNode> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );

        for(int i = 0 ; i < lists.length ; i++){
            if(lists[i] != null){
                pq.add(lists[i]);
            }
        }
        ListNode newNode = new ListNode(-1);
        ListNode dummy = newNode;

        while(!pq.isEmpty()){
            ListNode node = pq.poll();
            dummy.next = node;
            dummy = dummy.next;

            if(node.next != null){
                pq.add(node.next);
            }
        }
        return newNode.next;

    }
}
