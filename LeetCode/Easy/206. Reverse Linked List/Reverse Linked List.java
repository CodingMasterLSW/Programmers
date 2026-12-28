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
    public ListNode reverseList(ListNode head) {
        Stack<Integer> arr = new Stack<>();
        
        ListNode start = head;
        if (start == null) {
            return null;
        }
       
        while(true) {
            arr.push(start.val); // 5 
            if (start.next == null) { // null 
                break;
            }
            start = start.next;
        }

        ListNode node = new ListNode();
        int value = arr.pop(); // 5
        node.val = value; // 5 
        
        ListNode current = node;

        while(!arr.isEmpty()) {
            int next = arr.pop();
            ListNode n = new ListNode(next);
            current.next = n;
            current = n;
        }
        return node;
    }

}