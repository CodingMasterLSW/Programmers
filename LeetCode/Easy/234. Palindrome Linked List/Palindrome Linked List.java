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
    public boolean isPalindrome(ListNode head) {
        List<Integer> arr = new ArrayList<>();

        ListNode current = head;
        while(current != null) {
            arr.add(current.val);
            current = current.next;
        }

        for (int i=0; i < arr.size() / 2; i++) {
            if (arr.get(i) != arr.get(arr.size()-1-i)) {
                return false;
            }
        }
        return true;
    }
}