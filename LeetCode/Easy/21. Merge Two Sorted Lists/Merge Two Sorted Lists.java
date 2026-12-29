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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        List<ListNode> arr = new ArrayList<>();

        ListNode current = list1;
        while(current != null) {
            arr.add(current);
            current = current.next;
        }

        ListNode current2 = list2;
        while(current2 != null) {
            arr.add(current2);
            current2 = current2.next;
        }
        Collections.sort(arr, (a, b) -> a.val - b.val); 

        if (arr.isEmpty()) {
            return null;
        }

        
        ListNode head = arr.get(0);
        ListNode n = head;

        for (int i=1; i<arr.size(); i++) {
            n.next = arr.get(i);
            n = n.next;
        }
       
        return head;
    }
}