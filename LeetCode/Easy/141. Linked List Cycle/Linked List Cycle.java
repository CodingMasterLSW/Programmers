/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode current = head;
        ListNode current2 = head;

        while(current2 != null && current2.next != null) {
            current = current.next;
            current2 = current2.next.next;

            if (current == current2) {
                return true;
            }
        }
        return false;
    }
}

// Time Complexity = O(N)
// Space Complexity = O(N)