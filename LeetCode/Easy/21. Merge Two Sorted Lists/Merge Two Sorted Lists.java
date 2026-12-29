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
        ListNode dummy = new ListNode();
        
        ListNode n = dummy; // list2의 1번 노드 

        // [2, 4] list1
        // [3, 4] list2
        while(list1 != null || list2 != null) {
            
            if (list1 == null) {
                n.next = list2;
                n = n.next;
                list2 = list2.next; 
                continue; 
            } else if (list2 == null) {
                n.next = list1;
                n = n.next;
                list1 = list1.next; 
                continue;
            }

            int v1 = list1.val; // 1
            int v2 = list2.val; // 3

            if (v1 < v2) {
                n.next = list1;
                n = n.next;
                list1 = list1.next;
            } else {
                n.next = list2; 
                n = n.next;
                list2 = list2.next;  
            }
        }
        return dummy.next;
    }
}