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
    public ListNode detectCycle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        boolean hasCycle = false;

        while(fast!= null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;

            if(slow == fast){
                hasCycle = true;
                break;
            }
        }

        if(!hasCycle){
            return null;
        }

        ListNode slow2 = head;

        while(slow2 != slow){
            slow = slow.next;
            slow2 = slow2.next;
        }

        return slow2;
        
    }
}
