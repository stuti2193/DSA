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
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        
        if (headA == null || headB == null) {
            return null;
        }

        ListNode a = headA;
        ListNode b = headB;

        // Traverse both lists
        while (a != b) {
            
            // If a reaches end, move to headB
            a = (a == null) ? headB : a.next;

            // If b reaches end, move to headA
            b = (b == null) ? headA : b.next;
        }

        // Either intersection node or null
        return a;
    }
}