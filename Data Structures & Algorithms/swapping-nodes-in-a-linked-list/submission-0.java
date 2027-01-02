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
    public ListNode swapNodes(ListNode head, int k) {

        ListNode front = head;

        int i = 1;

        while(i<k){
            front = front.next;
            i++;
        }

        int temp = front.val;

        ListNode reverseHead = reverse(head);
        ListNode back = reverseHead;

        i=1;
        while(i < k){
            back = back.next;
            i++;
        }

        front.val = back.val;

        back.val = temp;

        return reverse(reverseHead);
        
    }

    private ListNode reverse(ListNode head){
        if(head == null || head.next == null){
            return head;
        }

        ListNode prev = null;
        ListNode curr = head;

        while(curr != null){
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }

        return prev;
    }
}
