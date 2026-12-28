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
        // empty case
        if (head == null) {
            return null;
        }

        ListNode prev = null; // 1
        ListNode current = head; // 2
        
        while(true) {
            System.out.println("a");
            if (current.next == null) {
                current.next = prev;
                return current;
            }

            ListNode nextLoop = current.next;  // 2
            current.next = prev; // 1 -> null
            prev = current; 
            current = nextLoop; 
        }
    }
}

// null <- 1 

// {1, 2, 3, 4, 5}

// condition 1) if empty -> return null

// start = 1

// loop 1)
// null <- 1 
// loop 2)
// 1 <- 2
// loop 3)
// 2 <- 3 
// ...
// more specific 


// 1 -> 2 


// node tmp = 2 (basically next)
// node next = 1 (reserver next direction)
// start tmp.next
